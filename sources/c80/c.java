package c80;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final d f20642a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20643b;

    public c(d resultType, b requestParams, String resultXml) {
        o.g(resultType, "resultType");
        o.g(requestParams, "requestParams");
        o.g(resultXml, "resultXml");
        this.f20642a = resultType;
        this.f20643b = resultXml;
    }

    public /* synthetic */ c(d dVar, b bVar, String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? d.f20644d : dVar, bVar, (i16 & 4) != 0 ? "" : str);
    }
}
