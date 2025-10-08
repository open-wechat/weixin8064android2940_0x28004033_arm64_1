package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Range;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f92500d;

    /* renamed from: e */
    public int f92501e;

    /* renamed from: f */
    public final /* synthetic */ EmojiEditorActivity f92502f;

    /* renamed from: g */
    public final /* synthetic */ File f92503g;

    /* renamed from: h */
    public final /* synthetic */ Rect f92504h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.f0 f92505i;

    /* renamed from: m */
    public final /* synthetic */ kotlin.jvm.internal.f0 f92506m;

    /* renamed from: n */
    public final /* synthetic */ Bitmap f92507n;

    /* renamed from: o */
    public final /* synthetic */ List f92508o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(EmojiEditorActivity emojiEditorActivity, File file, Rect rect, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, Bitmap bitmap, List list, Continuation continuation) {
        super(2, continuation);
        this.f92502f = emojiEditorActivity;
        this.f92503g = file;
        this.f92504h = rect;
        this.f92505i = f0Var;
        this.f92506m = f0Var2;
        this.f92507n = bitmap;
        this.f92508o = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f92502f, this.f92503g, this.f92504h, this.f92505i, this.f92506m, this.f92507n, this.f92508o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        st1.a bVar;
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f92501e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        EmojiEditorActivity emojiEditorActivity = this.f92502f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String strB = q7.b("emoji-editor");
            if (!w6.k(strB) && !w6.v(strB)) {
                throw new IllegalStateException(("Failed to create emoji temp directory: " + strB).toString());
            }
            str = strB + '/' + System.currentTimeMillis();
            if (!w6.e(str)) {
                throw new IllegalStateException(("Failed to create emoji output file: " + str).toString());
            }
            boolean z16 = emojiEditorActivity.f92375e;
            Bitmap bitmap = this.f92507n;
            kotlin.jvm.internal.f0 f0Var2 = this.f92506m;
            kotlin.jvm.internal.f0 f0Var3 = this.f92505i;
            Rect rect = this.f92504h;
            File file = this.f92503g;
            if (z16) {
                String absolutePath = file.getAbsolutePath();
                kotlin.jvm.internal.o.f(absolutePath, "getAbsolutePath(...)");
                st1.i iVar = new st1.i(absolutePath, str);
                kotlin.jvm.internal.o.g(rect, "<set-?>");
                iVar.f358852a = rect;
                iVar.f358853b = f0Var3.f292775d;
                iVar.f358854c = f0Var2.f292775d;
                iVar.f358855d = bitmap;
                Range range = emojiEditorActivity.P6().f386021e;
                kotlin.jvm.internal.o.g(range, "<set-?>");
                iVar.f358894g = range;
                bVar = iVar;
            } else if (emojiEditorActivity.f92376f) {
                String absolutePath2 = file.getAbsolutePath();
                kotlin.jvm.internal.o.f(absolutePath2, "getAbsolutePath(...)");
                bVar = new st1.b(absolutePath2, str);
            } else {
                String absolutePath3 = file.getAbsolutePath();
                kotlin.jvm.internal.o.f(absolutePath3, "getAbsolutePath(...)");
                st1.c cVar = new st1.c(absolutePath3, str);
                cVar.f358853b = f0Var3.f292775d;
                cVar.f358854c = f0Var2.f292775d;
                kotlin.jvm.internal.o.g(rect, "<set-?>");
                cVar.f358852a = rect;
                cVar.f358855d = bitmap;
                vt1.d dVarP6 = emojiEditorActivity.P6();
                vt1.c cVar2 = dVarP6 instanceof vt1.c ? (vt1.c) dVarP6 : null;
                cVar.f358859f = cVar2 != null ? cVar2.f386016h : null;
                bVar = cVar;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "generate: file=" + str + ", clipBounds: " + rect + ", timeRange: " + emojiEditorActivity.P6().f386021e + ", width: " + f0Var3.f292775d + ", height: " + f0Var2.f292775d, null);
            this.f92500d = str;
            this.f92501e = 1;
            objB = bVar.b(this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                if (i16 == 3) {
                    ResultKt.throwOnFailure(obj);
                }
                if (i16 == 4) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f92500d;
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        if (!((Boolean) objB).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EmojiEditorActivity", "generate emoji failed", null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            y0 y0Var = new y0(emojiEditorActivity, null);
            this.f92500d = null;
            this.f92501e = 2;
            return kotlinx.coroutines.l.g(f3Var, y0Var, this) == aVar ? aVar : f0Var;
        }
        String strQ = w6.q(str);
        int iL = (int) w6.l(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "successfully generated emoji, saved in " + str + ", md5=" + strQ + ", size=" + iL, null);
        File file2 = new File(nt1.b0.a(), strQ);
        if (!w6.y(str, file2.getAbsolutePath(), true)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EmojiEditorActivity", "Failed to move file: " + str + " -> " + file2, null);
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
            z0 z0Var = new z0(emojiEditorActivity, null);
            this.f92500d = null;
            this.f92501e = 3;
            return kotlinx.coroutines.l.g(f3Var2, z0Var, this) == aVar ? aVar : f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "rename " + str + " to " + file2, null);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        EmojiInfo emojiInfoD1 = r4.f().c().d1(strQ, "", 65, (emojiEditorActivity.f92375e || emojiEditorActivity.f92376f) ? 2 : 1, iL, "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "EmojiInfo created: " + emojiInfoD1, null);
        if (emojiEditorActivity.f92393z != 46) {
            kotlinx.coroutines.o0 o0Var3 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var3 = kotlinx.coroutines.internal.b0.f293133a;
            a1 a1Var = new a1(emojiEditorActivity, strQ, this.f92508o, null);
            this.f92500d = null;
            this.f92501e = 4;
            return kotlinx.coroutines.l.g(f3Var3, a1Var, this) == aVar ? aVar : f0Var;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = emojiEditorActivity.B;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        Intent intent = new Intent();
        intent.putExtra("md5", emojiInfoD1.getMd5());
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, emojiInfoD1.b0());
        emojiEditorActivity.setResult(-1, intent);
        emojiEditorActivity.finish();
        return f0Var;
    }
}
