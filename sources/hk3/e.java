package hk3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import com.tencent.mm.sdk.platformtools.m2;
import e80.a2;
import e80.b2;
import e80.c2;
import e80.i1;
import e80.j1;
import e80.k1;
import e80.l1;
import e80.m1;
import e80.n1;
import e80.o1;
import e80.p1;
import e80.q1;
import e80.r1;
import e80.s1;
import e80.t1;
import e80.u1;
import e80.v1;
import e80.w1;
import e80.x1;
import e80.y1;
import e80.z1;
import gf0.n;
import gf0.o;
import gk.g0;
import nt0.p2;
import oh5.j;
import qq4.p;
import qq4.q;
import s65.q5;
import ul.t;

/* loaded from: classes13.dex */
public final class e implements p {

    /* renamed from: a */
    public final /* synthetic */ StickerEditorContainer f262439a;

    /* renamed from: b */
    public final /* synthetic */ i1 f262440b;

    public e(StickerEditorContainer stickerEditorContainer, i1 i1Var) {
        this.f262439a = stickerEditorContainer;
        this.f262440b = i1Var;
    }

    public final void a(p2 status, gf0.f fVar) {
        o oVarK;
        c2 c2Var;
        kotlin.jvm.internal.o.g(status, "status");
        if (!(fVar instanceof n)) {
            boolean z16 = fVar instanceof gf0.h;
        }
        StickerEditorContainer stickerEditorContainer = this.f262439a;
        String str = stickerEditorContainer.f147121d;
        status.toString();
        bitmapR = null;
        Bitmap bitmapR = null;
        switch (status.ordinal()) {
            case 0:
                q5 q5Var = stickerEditorContainer.f147123f;
                if (q5Var != null) {
                    q5Var.i(false);
                }
                q5 q5Var2 = stickerEditorContainer.f147123f;
                if (q5Var2 != null && q5Var2.D) {
                    m2.j(q5Var2.f352602x, "hideCurrentItemOnEditText: ", null);
                    gf0.f fVarG = q5Var2.g();
                    if (fVarG != null) {
                        q presenter = q5Var2.getPresenter();
                        g0 g0Var = presenter != null ? (g0) ((qq4.n) presenter).d(q5Var2.getTargetFeatureType()) : null;
                        ul.g gVar = g0Var != null ? (ul.g) g0Var.d() : null;
                        hf0.a aVar = fVarG instanceof hf0.a ? (hf0.a) fVarG : null;
                        if (aVar != null) {
                            aVar.E = false;
                        }
                        if (gVar != null) {
                            gVar.b(fVarG.s());
                        }
                        if (g0Var != null) {
                            g0Var.q();
                        }
                    }
                }
                c2Var = x1.f219722c;
                break;
            case 1:
                c2Var = y1.f219723c;
                break;
            case 2:
                c2 c2Var2 = z1.f219725c;
                t currentItemCache = stickerEditorContainer.getCurrentItemCache();
                if (currentItemCache != null && (oVarK = currentItemCache.k(true)) != null) {
                    bitmapR = oVarK.r();
                }
                c2Var2.f219639a = bitmapR;
                c2Var2.f219640b = stickerEditorContainer.e();
                c2Var = c2Var2;
                break;
            case 3:
                c2Var = a2.f219634c;
                break;
            case 4:
                c2Var = s1.f219700c;
                break;
            case 5:
                c2Var = t1.f219703c;
                break;
            case 6:
                c2Var = u1.f219704c;
                break;
            case 7:
                c2Var = m1.f219685c;
                break;
            case 8:
                c2Var = p1.f219694c;
                break;
            case 9:
                c2Var = o1.f219690c;
                break;
            case 10:
                c2Var = n1.f219689c;
                break;
            case 11:
                c2Var = j1.f219679c;
                break;
            case 12:
                c2Var = l1.f219684c;
                break;
            case 13:
                c2Var = k1.f219680c;
                break;
            case 14:
                c2Var = b2.f219638c;
                break;
            case 15:
                c2Var = v1.f219706c;
                break;
            case 16:
                c2Var = q1.f219695c;
                break;
            case 17:
                c2Var = r1.f219699c;
                break;
            case 18:
                c2Var = w1.f219707c;
                break;
            default:
                throw new j();
        }
        this.f262440b.f219675d.invoke(c2Var);
    }
}
