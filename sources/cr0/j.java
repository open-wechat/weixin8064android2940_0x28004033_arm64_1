package cr0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.model.time.MJTime;
import jr0.u;
import kotlin.jvm.internal.o;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f205491a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f205492b;

    /* renamed from: c, reason: collision with root package name */
    public final MJRecordingFinishInfo f205493c;

    /* renamed from: d, reason: collision with root package name */
    public final vt2 f205494d;

    /* renamed from: e, reason: collision with root package name */
    public final String f205495e;

    /* renamed from: f, reason: collision with root package name */
    public final u f205496f;

    /* renamed from: g, reason: collision with root package name */
    public final MJTime f205497g;

    public j(int i16, boolean z16, MJRecordingFinishInfo mJRecordingFinishInfo, vt2 vt2Var, String str, u uVar, MJTime mJTime) {
        this.f205491a = i16;
        this.f205492b = z16;
        this.f205493c = mJRecordingFinishInfo;
        this.f205494d = vt2Var;
        this.f205495e = str;
        this.f205496f = uVar;
        this.f205497g = mJTime;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f205491a == jVar.f205491a && this.f205492b == jVar.f205492b && o.b(this.f205493c, jVar.f205493c) && o.b(this.f205494d, jVar.f205494d) && o.b(this.f205495e, jVar.f205495e) && o.b(this.f205496f, jVar.f205496f) && o.b(this.f205497g, jVar.f205497g);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f205491a) * 31) + Boolean.hashCode(this.f205492b)) * 31;
        MJRecordingFinishInfo mJRecordingFinishInfo = this.f205493c;
        int iHashCode2 = (iHashCode + (mJRecordingFinishInfo == null ? 0 : mJRecordingFinishInfo.hashCode())) * 31;
        vt2 vt2Var = this.f205494d;
        int iHashCode3 = (iHashCode2 + (vt2Var == null ? 0 : vt2Var.hashCode())) * 31;
        String str = this.f205495e;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        u uVar = this.f205496f;
        int iHashCode5 = (iHashCode4 + (uVar == null ? 0 : uVar.hashCode())) * 31;
        MJTime mJTime = this.f205497g;
        return iHashCode5 + (mJTime != null ? mJTime.hashCode() : 0);
    }

    public String toString() {
        return "TemplateResult(result=" + this.f205491a + ", isVideo=" + this.f205492b + ", finishInfo=" + this.f205493c + ", templateInfo=" + this.f205494d + ", selectedMjMusicId=" + this.f205495e + ", musicState=" + this.f205496f + ", coverStartTime=" + this.f205497g + ')';
    }
}
