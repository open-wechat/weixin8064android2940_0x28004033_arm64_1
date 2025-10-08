package c72;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.e16;
import wq4.h16;
import wq4.qe0;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f20057d;

    /* renamed from: e */
    public final /* synthetic */ p1 f20058e;

    /* renamed from: f */
    public final /* synthetic */ int f20059f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(p1 p1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f20058e = p1Var;
        this.f20059f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f20058e, this.f20059f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        Object[] objArr;
        oh5.f0 f0Var2;
        Object objI;
        int i16;
        qe0 qe0VarH;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f20057d;
        oh5.f0 f0Var3 = oh5.f0.f319900a;
        p1 p1Var = this.f20058e;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            e16 e16VarP3 = p1Var.f20129a.P3(this.f20059f, 0, "");
            this.f20057d = 1;
            p1Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            boolean z16 = e16VarP3.f397844h.f408221e.size() > 0;
            boolean z17 = e16VarP3.f397844h.f408220d.size() > 0;
            x xVar = p1Var.f20129a;
            Bitmap bitmap = ((h62.g) xVar.business(h62.g.class)).f259261h;
            String str = p1Var.f20130b;
            if (z17 && bitmap != null) {
                LinkedList textItemRestoreDataList = e16VarP3.f397844h.f408220d;
                kotlin.jvm.internal.o.f(textItemRestoreDataList, "textItemRestoreDataList");
                ve0 ve0Var = (ve0) ph5.n0.X(textItemRestoreDataList);
                if (ve0Var != null) {
                    if (ve0Var.f412442q == null) {
                        ve0Var.f412442q = new h16();
                    }
                    h16 h16Var = ve0Var.f412442q;
                    h16Var.f400457d = true;
                    h16Var.f400459f = bitmap.getHeight();
                    h16Var.f400458e = bitmap.getWidth();
                    StringBuilder sb6 = new StringBuilder("dropBitmap set genExtraConfig:");
                    h16 genExtraConfig = ve0Var.f412442q;
                    kotlin.jvm.internal.o.f(genExtraConfig, "genExtraConfig");
                    sb6.append(ah0.b0.g(genExtraConfig));
                    com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                }
            }
            StringBuilder sb7 = new StringBuilder("dropBitmap,needPic:");
            sb7.append(z16);
            sb7.append(",needText:");
            sb7.append(z17);
            sb7.append(",lastTextBitmap:");
            sb7.append(bitmap);
            sb7.append('(');
            sb7.append(bitmap != null ? new Integer(bitmap.getWidth()) : null);
            sb7.append('*');
            sb7.append(bitmap != null ? new Integer(bitmap.getHeight()) : null);
            sb7.append("), ");
            sb7.append(h62.g.f259258u.a(e16VarP3));
            sb7.append('!');
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            f0Var = f0Var3;
            e80.a1 a1VarAa = ((d80.h2) ((e80.b1) bv4.n0.c(e80.b1.class))).aa(xVar.B3(), e16VarP3, new e80.i1(new i1(p1Var, nVar), new j1(p1Var, nVar), new k1(p1Var, nVar), new l1(p1Var)));
            if (a1VarAa != null) {
                p1Var.f20132d = a1VarAa;
                if (z17) {
                    if (bitmap != null) {
                        qe0 editorItemRestoreData = e16VarP3.f397844h;
                        kotlin.jvm.internal.o.f(editorItemRestoreData, "editorItemRestoreData");
                        i16 = 1;
                        qe0VarH = ((StickerEditorContainer) a1VarAa).h(1, editorItemRestoreData, bitmap);
                    } else {
                        i16 = 1;
                        qe0VarH = null;
                    }
                    xVar.i4("dropBitmap", qe0VarH);
                } else {
                    i16 = 1;
                }
                objArr = null;
                if (!z16) {
                    e80.a1.a(a1VarAa, null, i16, null);
                }
                f0Var2 = f0Var;
            } else {
                objArr = null;
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "dropBitmap fail,sticker editor container is null!", objArr);
                nVar.a(Boolean.FALSE);
            }
            objI = rVar.i();
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
            f0Var = f0Var3;
        }
        boolean zBooleanValue = ((Boolean) objI).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(p1Var.f20130b, "dropBitmap suc:" + zBooleanValue, null);
        return f0Var;
    }
}
