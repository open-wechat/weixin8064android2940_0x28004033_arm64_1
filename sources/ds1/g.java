package ds1;

import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes7.dex */
public abstract class g {

    /* renamed from: a */
    public static final String[] f215738a = {StateEvent.Name.MESSAGE, "ImgInfo2", "videoinfo2", "rconversation", "appattach"};

    /* renamed from: b */
    public static final oh5.g f215739b = oh5.h.a(f.f215737d);

    /* renamed from: c */
    public static final oh5.g f215740c = oh5.h.a(d.f215735d);

    public static void a(int i16, long j16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            j16 = 1;
        }
        ql3.f.INSTANCE.idkeyStat(181L, i16, j16, true);
    }
}
