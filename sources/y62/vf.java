package y62;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import wq4.fv0;

/* loaded from: classes3.dex */
public final class vf extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ fv0 f431982d;

    /* renamed from: e */
    public final /* synthetic */ ag f431983e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf(fv0 fv0Var, ag agVar) {
        super(1);
        this.f431982d = fv0Var;
        this.f431983e = agVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ag agVar = this.f431983e;
        if (zBooleanValue) {
            if (ph5.z.E(new Integer[]{1, 5}, Integer.valueOf(this.f431982d.getInteger(0)))) {
                ((zd2.v0) agVar.business(zd2.v0.class)).f444219s5 = true;
            }
            FinderObjectDesc finderObjectDesc = agVar.f430232p;
            FinderMedia finderMedia = agVar.f430233q;
            if (finderObjectDesc != null && finderMedia != null) {
                agVar.N3(finderObjectDesc, finderMedia);
            }
        } else {
            Context contextB3 = agVar.B3();
            d05.z zVar = d05.z.f207384a;
            if (!(contextB3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a((AppCompatActivity) contextB3).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).K3();
        }
        return oh5.f0.f319900a;
    }
}
