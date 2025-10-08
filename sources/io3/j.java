package io3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final List f271767a = new ArrayList();

    public j(i iVar) {
        if (iVar == null || iVar.f271766c == null) {
            return;
        }
        for (int i16 = 0; i16 < iVar.f271766c.length; i16++) {
            m2.j("MicroMsg.WordDetectDetailResultWrapper", "%d ratio %f", Integer.valueOf(i16), Float.valueOf(iVar.f271766c[i16]));
            this.f271767a.add(Float.valueOf(iVar.f271766c[i16]));
        }
    }
}
