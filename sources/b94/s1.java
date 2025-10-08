package b94;

import com.tencent.unit_rc.BaseObject;
import gf5.bc0;

/* loaded from: classes9.dex */
public class s1 extends BaseObject implements q1 {

    /* renamed from: d, reason: collision with root package name */
    public bc0 f13498d = bc0.values()[0];

    /* renamed from: e, reason: collision with root package name */
    public String f13499e = "";

    /* renamed from: f, reason: collision with root package name */
    public t2 f13500f = t2.f13509n;

    @Override // b94.q1
    public void J0(t2 playTaskType) {
        kotlin.jvm.internal.o.g(playTaskType, "playTaskType");
        this.f13500f = playTaskType;
        notifyFieldUpdated(2);
    }

    @Override // b94.q1
    public t2 V() {
        return this.f13500f;
    }

    @Override // b94.q1
    public void a1(String appName) {
        kotlin.jvm.internal.o.g(appName, "appName");
        this.f13499e = appName;
        notifyFieldUpdated(1);
    }

    @Override // b94.q1
    public String c0() {
        return this.f13499e;
    }

    @Override // b94.q1
    public bc0 getAppId() {
        return this.f13498d;
    }

    @Override // b94.q1
    public void q(bc0 appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f13498d = appId;
        notifyFieldUpdated(0);
    }
}
