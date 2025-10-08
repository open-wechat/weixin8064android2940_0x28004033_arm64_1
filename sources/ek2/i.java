package ek2;

import android.graphics.Bitmap;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;
import ph5.n0;
import wq4.ji1;
import xj2.k1;
import zd2.v0;

/* loaded from: classes3.dex */
public final class i implements qi0.b {

    /* renamed from: a */
    public final /* synthetic */ t f221915a;

    public i(t tVar) {
        this.f221915a = tVar;
    }

    @Override // qi0.b
    public void P0() {
        a0 a0Var = k1.f424159r.a().f424176o;
        if (a0Var != null) {
            a0Var.d();
        }
    }

    @Override // qi0.b
    public void c1() {
        a0 a0Var = k1.f424159r.a().f424176o;
        if (a0Var != null) {
            a0Var.e(null);
        }
    }

    @Override // qi0.b
    public String d1() {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        String url;
        FinderObject finderObject2;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        t tVar = this.f221915a;
        tb2.e eVar = tVar.f221928f;
        String string = (eVar == null || (finderObject2 = ((v0) eVar.a(v0.class)).f444180m) == null || (objectDesc2 = finderObject2.getObjectDesc()) == null || (liveDesc = objectDesc2.getLiveDesc()) == null) ? null : liveDesc.getString(0);
        if (string == null || string.length() == 0) {
            tb2.e eVar2 = tVar.f221928f;
            string = (eVar2 == null || (finderObject = ((v0) eVar2.a(v0.class)).f444180m) == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null || (url = finderMedia.getUrl()) == null) ? "" : url;
        }
        return string == null ? "" : string;
    }

    @Override // qi0.b
    public Bitmap e1() {
        a0 a0Var = k1.f424159r.a().f424176o;
        if (a0Var != null) {
            return a0Var.f221889a.getBitmap();
        }
        return null;
    }

    @Override // qi0.b
    public boolean isPlaying() {
        a0 a0Var = k1.f424159r.a().f424176o;
        return a0Var != null && a0Var.f221889a.isPlaying();
    }
}
