package com.tencent.mm.media.proxy;

import kotlin.Metadata;
import kotlin.jvm.internal.o;
import or4.b;
import or4.k;
import or4.m;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/media/proxy/MediaEditorProxy;", "Lor4/b;", "", "getAccPath", "getAccPathRemote", "Lor4/k;", "serverProxy", "<init>", "(Lor4/k;)V", "plugin-mediaeditor_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class MediaEditorProxy extends b {
    public MediaEditorProxy(k kVar) {
        super(kVar);
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "MicroMsg.StoryCaptureProxy";
    }

    public static final void createInstance(k kVar) {
        new MediaEditorProxy(kVar);
    }

    public final String getAccPath() {
        String strE = j1.u().e();
        o.f(strE, "getExternalAccountPath(...)");
        return strE;
    }

    @m
    public final String getAccPathRemote() {
        String strE = j1.u().e();
        o.f(strE, "getExternalAccountPath(...)");
        return strE;
    }
}
