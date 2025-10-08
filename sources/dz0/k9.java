package dz0;

import io.flutter.plugin.common.EventChannel;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class k9 implements rt.d0, EventChannel.StreamHandler, wf1.w {

    /* renamed from: d, reason: collision with root package name */
    public EventChannel.EventSink f217254d;

    @Override // wf1.w
    public void b(String imageKey, String path, String usrname) {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(usrname, "usrname");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvatarChangedEventReceiver", "onAvatarLoadFromRemote: ".concat(usrname), null);
        ((rd5.t0) rd5.t0.f344539d).B(new j9(this, usrname));
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvatarChangedEventReceiver", "onCancel", null);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        ((HashSet) com.tencent.mm.modelavatar.b1.aa().f66425i).remove(this);
        this.f217254d = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink events) {
        kotlin.jvm.internal.o.g(events, "events");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvatarChangedEventReceiver", "onListen", null);
        this.f217254d = events;
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        ((HashSet) com.tencent.mm.modelavatar.b1.aa().f66425i).add(this);
        ((wf1.p) ((rt.b0) bv4.n0.c(rt.b0.class))).aa(this);
    }
}
