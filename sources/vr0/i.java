package vr0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f385618a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f385619b = new LinkedHashMap();

    public final void a(List aiPathList, List sourcePathList) {
        o.g(aiPathList, "aiPathList");
        o.g(sourcePathList, "sourcePathList");
        m2.j("MicroMsg.AITemplateSession", "recordAIAsset2SourcePath: " + aiPathList.size() + ", " + sourcePathList.size(), null);
        for (oh5.l lVar : n0.X0(aiPathList, sourcePathList)) {
            f385619b.put((String) lVar.f319907d, (String) lVar.f319908e);
        }
    }
}
