package com.tencent.mm.plugin.emoji.ui;

import android.util.Size;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f92699d;

    /* renamed from: e */
    public /* synthetic */ Object f92700e;

    /* renamed from: f */
    public final /* synthetic */ EmojiEditorActivity f92701f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(EmojiEditorActivity emojiEditorActivity, Continuation continuation) {
        super(2, continuation);
        this.f92701f = emojiEditorActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t1 t1Var = new t1(this.f92701f, continuation);
        t1Var.f92700e = obj;
        return t1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f92699d;
        EmojiEditorActivity emojiEditorActivity = this.f92701f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f92700e;
            vt1.d dVarP6 = emojiEditorActivity.P6();
            this.f92700e = x0Var;
            this.f92699d = 1;
            objC = dVarP6.c(this);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new oh5.d();
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        rt1.a aVar2 = (rt1.a) objC;
        if (aVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EmojiEditorActivity", "failed to setup render view", null);
            emojiEditorActivity.setResult(0);
            emojiEditorActivity.finish();
            emojiEditorActivity.f92392y = 1L;
            return oh5.f0.f319900a;
        }
        View viewFindViewById = emojiEditorActivity.findViewById(R.id.im7);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupMedia$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupMedia$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        emojiEditorActivity.P6().a().addOnLayoutChangeListener(new r1(emojiEditorActivity));
        emojiEditorActivity.W6(aVar2);
        emojiEditorActivity.f92390w = aVar2 == rt1.a.f349410f;
        if (aVar2 == rt1.a.f349409e) {
            emojiEditorActivity.A.f53229o++;
        }
        Size size = (Size) ((kotlinx.coroutines.flow.g3) emojiEditorActivity.P6().f386020d).getValue();
        if (size.getWidth() != 0) {
            EmojiEditorClipView emojiEditorClipView = emojiEditorActivity.f92387t;
            if (emojiEditorClipView == null) {
                kotlin.jvm.internal.o.o("clipView");
                throw null;
            }
            int width = size.getWidth();
            int height = size.getHeight();
            emojiEditorClipView.f92076f = width;
            emojiEditorClipView.f92077g = height;
            emojiEditorClipView.invalidate();
            EmojiEditorPreviewLayout emojiEditorPreviewLayoutO6 = emojiEditorActivity.O6();
            int width2 = size.getWidth();
            int height2 = size.getHeight();
            emojiEditorPreviewLayoutO6.f92101d = width2;
            emojiEditorPreviewLayoutO6.f92102e = height2;
            emojiEditorPreviewLayoutO6.requestLayout();
        }
        kotlinx.coroutines.flow.i2 i2Var = emojiEditorActivity.P6().f386020d;
        s1 s1Var = new s1(emojiEditorActivity);
        this.f92700e = null;
        this.f92699d = 2;
        if (((kotlinx.coroutines.flow.g3) i2Var).a(s1Var, this) == aVar) {
            return aVar;
        }
        throw new oh5.d();
    }
}
