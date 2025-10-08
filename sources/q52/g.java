package q52;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import oe2.s4;
import xm2.oa;

/* loaded from: classes2.dex */
public final class g implements oa {

    /* renamed from: d */
    public final /* synthetic */ h f333206d;

    public g(h hVar) {
        this.f333206d = hVar;
    }

    @Override // xm2.oa
    public void B(int i16, int i17, s4 video) {
        kotlin.jvm.internal.o.g(video, "video");
    }

    @Override // xm2.oa
    public void D(int i16, s4 video, dm.g gVar) {
        kotlin.jvm.internal.o.g(video, "video");
        m2.j("FinderAudioExtractor", "[onFinishDownload] ret:" + i16 + ", fileExist:" + up4.a.b(video.getPath()) + ", fileSize:" + up4.a.f(video.getPath()), null);
        this.f333206d.f333211d = i16 == 0;
        if (!this.f333206d.f333211d) {
            h hVar = this.f333206d;
            hVar.getClass();
            ah0.v.V(new f(hVar));
        } else {
            h hVar2 = this.f333206d;
            String path = video.getPath();
            FinderItem finderItem = this.f333206d.f333209b;
            hVar2.a(path, finderItem != null ? finderItem.getId() : 0L);
        }
    }

    @Override // xm2.oa
    public void m(s4 video) {
        kotlin.jvm.internal.o.g(video, "video");
    }

    @Override // xm2.oa
    public void o(String mediaId, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // xm2.oa
    public void q(s4 video, dm.n nVar, dm.g gVar) {
        kotlin.jvm.internal.o.g(video, "video");
    }

    @Override // xm2.oa
    public void z(int i16, int i17, s4 video, boolean z16) {
        kotlin.jvm.internal.o.g(video, "video");
    }
}
