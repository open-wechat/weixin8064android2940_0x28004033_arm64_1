package com.tencent.mm.plugin.appbrand.jsapi.webview;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.k0;
import com.tencent.mm.feature.emoji.m0;
import com.tencent.mm.feature.emoji.q0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f78952d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f78953e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EmojiFetcher$EmojiArgs f78954f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f78955g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(EmojiFetcher$EmojiArgs emojiFetcher$EmojiArgs, com.tencent.mm.ipcinvoker.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f78954f = emojiFetcher$EmojiArgs;
        this.f78955g = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f78954f, this.f78955g, continuation);
        fVar.f78953e = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        byte[] bArrAa;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f78952d;
        String str2 = null;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f78953e;
            EmojiFetcher$EmojiArgs args = this.f78954f;
            kotlin.jvm.internal.o.f(args, "$args");
            this.f78953e = x0Var;
            this.f78952d = 1;
            if (((q0) ((z5) n0.c(z5.class))).ma()) {
                m2.e("MicroMsg.AppBrandHTMLWebView.EmojiFetcher.MMLogic", "load with args:" + args + ", invalid state, emojiMgr is NULL", null);
                obj = null;
            } else {
                h0 h0Var = new h0();
                IEmojiInfo iEmojiInfoGa = ((q0) ((z5) n0.c(z5.class))).ga(args.f78937d);
                h0Var.f292782d = iEmojiInfoGa;
                if (iEmojiInfoGa == null) {
                    ((k0) ((v5) n0.c(v5.class))).getClass();
                    EmojiInfo emojiInfo = new EmojiInfo();
                    emojiInfo.field_md5 = args.f78937d;
                    emojiInfo.field_groupId = args.f78940g;
                    emojiInfo.field_encrypturl = args.f78938e;
                    emojiInfo.field_aeskey = args.f78939f;
                    emojiInfo.field_catalog = 65;
                    emojiInfo.field_designerID = args.f78941h;
                    emojiInfo.field_temp = 1;
                    h0Var.f292782d = emojiInfo;
                    ((k0) ((v5) n0.c(v5.class))).aa((IEmojiInfo) h0Var.f292782d);
                }
                Object obj2 = h0Var.f292782d;
                kotlin.jvm.internal.o.d(obj2);
                if (((IEmojiInfo) obj2).S1()) {
                    m2.j("MicroMsg.AppBrandHTMLWebView.EmojiFetcher.MMLogic", "load with args:" + args + ", return cached info", null);
                    obj = (IEmojiInfo) h0Var.f292782d;
                } else {
                    kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                    rVar.j();
                    ((m0) ((w5) n0.c(w5.class))).aa((IEmojiInfo) h0Var.f292782d, new e(args, rVar, h0Var));
                    obj = rVar.i();
                }
            }
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        IEmojiInfo iEmojiInfo = (IEmojiInfo) obj;
        if (iEmojiInfo == null) {
            com.tencent.mm.ipcinvoker.r rVar2 = this.f78955g;
            if (rVar2 != null) {
                rVar2.a(null);
            }
            return f0.f319900a;
        }
        if (((q0) ((z5) n0.c(z5.class))).ma()) {
            m2.e("MicroMsg.AppBrandHTMLWebView.EmojiFetcher.MMLogic", "decode with md5:" + iEmojiInfo.getMd5() + ", invalid state, emojiMgr is NULL", null);
            bArrAa = null;
        } else {
            bArrAa = ((q0) ((z5) n0.c(z5.class))).aa(iEmojiInfo);
        }
        if (bArrAa != null) {
            if (!(bArrAa.length == 0)) {
                synchronized (vj0.b.class) {
                    str = vj0.b.e() + "appbrand/emojicache/";
                }
                String str3 = str + iEmojiInfo.getMd5() + ".data";
                try {
                    w6.v(str);
                    w6.T(str3, bArrAa, 0, bArrAa.length);
                    str2 = str3;
                } catch (IOException unused) {
                }
                com.tencent.mm.ipcinvoker.r rVar3 = this.f78955g;
                if (rVar3 != null) {
                    rVar3.a(new IPCString(str2));
                }
                return f0.f319900a;
            }
        }
        com.tencent.mm.ipcinvoker.r rVar4 = this.f78955g;
        if (rVar4 != null) {
            rVar4.a(null);
        }
        return f0.f319900a;
    }
}
