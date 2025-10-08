package p63;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class e implements dm.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f325287d;

    public e(h hVar) {
        this.f325287d = hVar;
    }

    @Override // dm.e
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.e
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }

    @Override // dm.e
    public int x(String str, dm.f fVar, dm.g gVar) {
        List listD = this.f325287d.d(str);
        h hVar = this.f325287d;
        StringBuilder sb6 = new StringBuilder("progressFinishLength:");
        sb6.append(fVar != null ? fVar.field_finishedLength : -123456L);
        sb6.append(" sceneResultRet:");
        sb6.append(gVar != null ? gVar.field_retCode : -123456);
        if (!h.a(hVar, str, listD, "callback", "preloader", sb6.toString())) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            it.next();
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            s.e.a(it5.next());
            if (fVar != null) {
                m2.j("MMMarsTaskDistributor", "callback preload by onProgress mediaId:" + str + " progressFinishLength:" + fVar.field_finishedLength + " task:null", null);
                o.d(str);
                throw null;
            }
        }
        return 1;
    }

    @Override // dm.e
    public int y(String str, dm.g gVar) {
        List listD = this.f325287d.d(str);
        h hVar = this.f325287d;
        StringBuilder sb6 = new StringBuilder("retCode:");
        sb6.append(gVar != null ? gVar.field_retCode : -123456);
        if (!h.a(hVar, str, listD, "onPreloadCompleted", "preloader", sb6.toString())) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            it.next();
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            s.e.a(it5.next());
            if (gVar != null) {
                m2.j("MMMarsTaskDistributor", "onPreloadCompleted preload by onPreloadCompleted mediaId:" + str + " retCode:" + gVar.field_retCode + " task:null", null);
                o.d(str);
                throw null;
            }
        }
        return 1;
    }
}
