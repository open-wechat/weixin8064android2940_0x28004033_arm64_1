package vh0;

import com.tencent.trtc.TRTCCloudDef;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: f, reason: collision with root package name */
    public static final TRTCCloudDef.TRTCParams f381701f = new TRTCCloudDef.TRTCParams(1400188366, "852082", "eJwtzE0LgkAUheH-creF3pnG8SK0iGhnEOiiwE01U1w-YlBTI-rvibo8zwvnC2mceJ2tIQLpIaynzca*Wn7wxBRIJLmUxhRX59hAJBSiINpoPRc7OK4tRBoVIc7WcjWKCEhK0oFYtOHneFvcM99w5ueZX6hdyQntb6XrkiqPV314HK7qlL9TbM-hof9ctvD7AxQcMac_", 12081, "", "");

    /* renamed from: g, reason: collision with root package name */
    public static final g f381702g = new g("test", 12081, 0, null, 0, 0, null, 0, 0, 0, null, 0, 0, 0, null, null, 0, 0, 262140, null);

    /* renamed from: a, reason: collision with root package name */
    public TRTCCloudDef.TRTCParams f381703a;

    /* renamed from: b, reason: collision with root package name */
    public g f381704b;

    /* renamed from: c, reason: collision with root package name */
    public h f381705c;

    /* renamed from: d, reason: collision with root package name */
    public final f f381706d;

    /* renamed from: e, reason: collision with root package name */
    public Long f381707e;

    public i(TRTCCloudDef.TRTCParams trtcParams, g liveRoomInfo, h jumpInfo) {
        kotlin.jvm.internal.o.g(trtcParams, "trtcParams");
        kotlin.jvm.internal.o.g(liveRoomInfo, "liveRoomInfo");
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        this.f381703a = trtcParams;
        this.f381704b = liveRoomInfo;
        this.f381705c = jumpInfo;
        f fVar = new f(false, false, false, 0, false, 31, null);
        this.f381706d = fVar;
        fVar.f381678c = false;
        fVar.f381676a = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f381703a, iVar.f381703a) && kotlin.jvm.internal.o.b(this.f381704b, iVar.f381704b) && kotlin.jvm.internal.o.b(this.f381705c, iVar.f381705c);
    }

    public int hashCode() {
        return (((this.f381703a.hashCode() * 31) + this.f381704b.hashCode()) * 31) + this.f381705c.hashCode();
    }

    public String toString() {
        return "LiveRoomModel(liveRoomInfo=" + this.f381704b + " liveName:" + this.f381704b.f381681a + ", trtcParams=(sdkAppId:" + this.f381703a.sdkAppId + ",uid:" + this.f381703a.userId + ",roomId:" + this.f381703a.roomId + "))";
    }
}
