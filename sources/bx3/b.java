package bx3;

import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import wu0.f;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f18622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18623e;

    public b(FinderObject finderObject, String str) {
        this.f18622d = finderObject;
        this.f18623e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList<FinderMedia> media;
        FinderMedia first;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper$uploadFinderVideoCover$1");
        FinderObject finderObject = this.f18622d;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc != null && (media = objectDesc.getMedia()) != null && (first = media.getFirst()) != null) {
            String str = first.getThumbUrl() + first.getThumb_url_token();
            String str2 = this.f18623e;
            String strC = f6.c(str2);
            w6.h(strC);
            vu0.a aVarB = vu0.a.b();
            f fVar = new f();
            fVar.f417285f = strC;
            fVar.f417281b = true;
            aVarB.d(str, fVar.a(), new a(strC, str2, finderObject, str));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper$uploadFinderVideoCover$1");
    }
}
