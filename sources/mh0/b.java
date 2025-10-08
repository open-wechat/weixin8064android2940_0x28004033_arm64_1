package mh0;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import ph5.c0;
import wk5.n0;

/* loaded from: classes7.dex */
public final class b {
    private long field_CreateTime;
    private long field_ExpiredTime;
    private String field_ForcePushId;
    private int field_Status;
    private int field_Type;

    public b(String field_ForcePushId, long j16, long j17, int i16, int i17) {
        o.g(field_ForcePushId, "field_ForcePushId");
        this.field_ForcePushId = field_ForcePushId;
        this.field_CreateTime = j16;
        this.field_ExpiredTime = j17;
        this.field_Status = i16;
        this.field_Type = i17;
    }

    public final String a() {
        return this.field_ForcePushId + ';' + this.field_CreateTime + ';' + this.field_ExpiredTime + ';' + this.field_Status + ';' + this.field_Type;
    }

    public final void b(String content) {
        o.g(content, "content");
        int i16 = 0;
        for (Object obj : n0.b0(content, new String[]{";"}, false, 0, 6, null)) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            String str = (String) obj;
            if (i16 == 0) {
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                this.field_ForcePushId = str;
            } else if (i16 == 1) {
                this.field_CreateTime = x8.E1(str);
            } else if (i16 == 2) {
                this.field_ExpiredTime = x8.E1(str);
            } else if (i16 == 3) {
                this.field_Status = x8.D1(str, 0);
            } else if (i16 == 4) {
                this.field_Type = x8.D1(str, 0);
            }
            i16 = i17;
        }
    }

    public final boolean c() {
        return this.field_Status == 1;
    }

    public final boolean d() {
        return System.currentTimeMillis() >= this.field_ExpiredTime;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.field_ForcePushId, bVar.field_ForcePushId) && this.field_CreateTime == bVar.field_CreateTime && this.field_ExpiredTime == bVar.field_ExpiredTime && this.field_Status == bVar.field_Status && this.field_Type == bVar.field_Type;
    }

    public int hashCode() {
        return (((((((this.field_ForcePushId.hashCode() * 31) + Long.hashCode(this.field_CreateTime)) * 31) + Long.hashCode(this.field_ExpiredTime)) * 31) + Integer.hashCode(this.field_Status)) * 31) + Integer.hashCode(this.field_Type);
    }

    public String toString() {
        return "LightPushForceNotifyData(field_ForcePushId=" + this.field_ForcePushId + ", field_CreateTime=" + this.field_CreateTime + ", field_ExpiredTime=" + this.field_ExpiredTime + ", field_Status=" + this.field_Status + ", field_Type=" + this.field_Type + ')';
    }
}
