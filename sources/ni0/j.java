package ni0;

import android.graphics.Bitmap;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;
import ph5.n0;
import qb2.nc;
import wq4.ji1;
import xh0.w;
import zd2.v0;

/* loaded from: classes3.dex */
public final class j implements qi0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f311559a;

    public j(s sVar) {
        this.f311559a = sVar;
    }

    @Override // qi0.b
    public void P0() {
        w wVar = this.f311559a.G1.f356126a;
        if (wVar != null) {
            w.y(wVar, false, 1, null);
        }
    }

    @Override // qi0.b
    public void c1() {
        w wVar = this.f311559a.G1.f356126a;
        if (wVar != null) {
            ((xh0.t) wVar).B();
        }
    }

    @Override // qi0.b
    public String d1() {
        v0 v0Var;
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObject finderObject2;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        qh0.g gVar = qh0.g.f336979a;
        if (qh0.g.f336980b == null) {
            return "";
        }
        nc ncVar = nc.f334681a;
        v0 v0Var2 = (v0) ncVar.i(v0.class);
        String string = (v0Var2 == null || (finderObject2 = v0Var2.f444180m) == null || (objectDesc2 = finderObject2.getObjectDesc()) == null || (liveDesc = objectDesc2.getLiveDesc()) == null) ? null : liveDesc.getString(0);
        if ((string == null || string.length() == 0) && ((v0Var = (v0) ncVar.i(v0.class)) == null || (finderObject = v0Var.f444180m) == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null || (string = finderMedia.getUrl()) == null)) {
            string = "";
        }
        return string == null ? "" : string;
    }

    @Override // qi0.b
    public Bitmap e1() {
        w wVar;
        s sVar = this.f311559a;
        if (sVar.D.e() || (wVar = sVar.G1.f356126a) == null) {
            return null;
        }
        return ((xh0.t) wVar).f(Bitmap.Config.ARGB_4444);
    }

    @Override // qi0.b
    public boolean isPlaying() {
        w wVar = this.f311559a.G1.f356126a;
        return wVar != null && ((xh0.t) wVar).u();
    }
}
