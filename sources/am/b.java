package am;

import com.tencent.wechat.aff.cara.CaraNativeContactBase;

/* loaded from: classes14.dex */
public class b implements CaraNativeContactBase {

    /* renamed from: a, reason: collision with root package name */
    public String f4278a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4279b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4280c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4281d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4282e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4283f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4284g;

    /* renamed from: h, reason: collision with root package name */
    public String f4285h;

    @Override // com.tencent.wechat.aff.cara.CaraNativeContactBase
    public String getDisplayName() {
        return this.f4285h;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeContactBase
    public boolean isGroup() {
        return this.f4280c;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeContactBase
    public boolean isMinimized() {
        return this.f4283f;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeContactBase
    public boolean isMute() {
        return this.f4282e;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeContactBase
    public boolean isOpenIM() {
        return this.f4281d;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeContactBase
    public boolean isPrivate() {
        return this.f4279b;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeContactBase
    public boolean isSessionStickyOnTop() {
        return this.f4284g;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeContactBase
    public String username() {
        return this.f4278a;
    }
}
