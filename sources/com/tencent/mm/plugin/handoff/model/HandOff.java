package com.tencent.mm.plugin.handoff.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.ball.model.BallInfo;
import gl.d4;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nx2.j;
import oa.b;
import oh5.l;
import wk5.b0;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0010\t\n\u0002\b\u0010\b'\u0018\u0000 ?2\u00020\u0001:\u0001@BE\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0007\u0012\u0006\u0010(\u001a\u00020\u0007\u0012\u0006\u0010+\u001a\u00020\u0007\u0012\b\b\u0002\u0010.\u001a\u00020\u0007\u0012\b\b\u0002\u00102\u001a\u000201\u0012\b\b\u0002\u00108\u001a\u00020\u0007\u00a2\u0006\u0004\b;\u0010<B\u0011\b\u0016\u0012\u0006\u0010=\u001a\u00020\u0013\u00a2\u0006\u0004\b;\u0010>J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H\u0016J\b\u0010\b\u001a\u00020\u0007H$J\b\u0010\t\u001a\u00020\u0000H&J\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\n\u0010\f\u001a\u0004\u0018\u00010\nH$J\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rJ\u0016\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH$J\b\u0010\u0012\u001a\u00020\u0007H\u0007J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0002H\u0016R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\"\u0010+\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\"\u0010.\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R\"\u00102\u001a\u0002018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u0010#\u001a\u0004\b9\u0010%\"\u0004\b:\u0010'\u00a8\u0006A"}, d2 = {"Lcom/tencent/mm/plugin/handoff/model/HandOff;", "Landroid/os/Parcelable;", "", "getDataType", "newHandOff", "", "update", "", "body", "copy", "Lcom/tencent/mm/plugin/ball/model/BallInfo;", "createBallInfo", "doCreateBallInfo", "Loh5/l;", "Lwq4/eg4;", "", "createMultiTaskInfo", "doCreateMultiTaskInfo", "build", "Landroid/os/Parcel;", "dest", "flags", "Loh5/f0;", "writeToParcel", "", "other", "equals", "hashCode", "handOffType", "I", "getHandOffType", "()I", "setHandOffType", "(I)V", "from", "Ljava/lang/String;", "getFrom", "()Ljava/lang/String;", "setFrom", "(Ljava/lang/String;)V", "to", "getTo", "setTo", "key", "getKey", "setKey", d4.COL_ID, "getId", "setId", "", "createTime", "J", "getCreateTime", "()J", "setCreateTime", "(J)V", "displaySourceName", "getDisplaySourceName", "setDisplaySourceName", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", b.SOURCE, "(Landroid/os/Parcel;)V", "Companion", "nx2/b", "handoff-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class HandOff implements Parcelable {
    public static final nx2.b Companion = new nx2.b(null);
    public static final String KId = "handoff#id";
    private long createTime;
    private String displaySourceName;
    private String from;
    private int handOffType;
    private String id;
    private String key;
    private String to;

    public HandOff(int i16, String from, String to5, String key, String id6, long j16, String displaySourceName) {
        o.g(from, "from");
        o.g(to5, "to");
        o.g(key, "key");
        o.g(id6, "id");
        o.g(displaySourceName, "displaySourceName");
        this.handOffType = i16;
        this.from = from;
        this.to = to5;
        this.key = key;
        this.id = id6;
        this.createTime = j16;
        this.displaySourceName = displaySourceName;
    }

    public static final String generateKey(int i16, int i17) {
        return Companion.a(i16, i17);
    }

    public abstract String body();

    public final String build() {
        return b0.b("\n    <handoff type=\"" + getDataType() + "\" id=\"" + this.id + "\" createtime=\"" + this.createTime + "\" from=\"" + this.from + "\" to=\"" + this.to + "\">\n        <handofftype>" + j.a(Integer.valueOf(this.handOffType)) + "</handofftype>\n        <displaySourceName>" + j.a(this.displaySourceName) + "</displaySourceName>\n        " + body() + "\n    </handoff>\n    ");
    }

    public abstract HandOff copy();

    public final BallInfo createBallInfo() {
        BallInfo ballInfoDoCreateBallInfo = doCreateBallInfo();
        if (ballInfoDoCreateBallInfo == null) {
            return null;
        }
        ballInfoDoCreateBallInfo.G.putString(KId, this.id);
        return ballInfoDoCreateBallInfo;
    }

    public final l createMultiTaskInfo() {
        return doCreateMultiTaskInfo();
    }

    public abstract BallInfo doCreateBallInfo();

    public abstract l doCreateMultiTaskInfo();

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandOff)) {
            return false;
        }
        HandOff handOff = (HandOff) other;
        return this.handOffType == handOff.handOffType && o.b(this.displaySourceName, handOff.displaySourceName) && o.b(this.from, handOff.from) && o.b(this.to, handOff.to) && o.b(this.key, handOff.key) && o.b(this.id, handOff.id);
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public abstract int getDataType();

    public final String getDisplaySourceName() {
        return this.displaySourceName;
    }

    public final String getFrom() {
        return this.from;
    }

    public final int getHandOffType() {
        return this.handOffType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTo() {
        return this.to;
    }

    public int hashCode() {
        return (((((((((this.handOffType * 31) + this.from.hashCode()) * 31) + this.to.hashCode()) * 31) + this.key.hashCode()) * 31) + this.id.hashCode()) * 31) + this.displaySourceName.hashCode();
    }

    public final void setCreateTime(long j16) {
        this.createTime = j16;
    }

    public final void setDisplaySourceName(String str) {
        o.g(str, "<set-?>");
        this.displaySourceName = str;
    }

    public final void setFrom(String str) {
        o.g(str, "<set-?>");
        this.from = str;
    }

    public final void setHandOffType(int i16) {
        this.handOffType = i16;
    }

    public final void setId(String str) {
        o.g(str, "<set-?>");
        this.id = str;
    }

    public final void setKey(String str) {
        o.g(str, "<set-?>");
        this.key = str;
    }

    public final void setTo(String str) {
        o.g(str, "<set-?>");
        this.to = str;
    }

    public boolean update(HandOff newHandOff) {
        o.g(newHandOff, "newHandOff");
        if (newHandOff.displaySourceName.length() > 0) {
            this.displaySourceName = newHandOff.displaySourceName;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.handOffType);
        dest.writeString(this.from);
        dest.writeString(this.to);
        dest.writeString(this.key);
        dest.writeString(this.id);
        dest.writeLong(this.createTime);
        dest.writeString(this.displaySourceName);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HandOff(int i16, String str, String str2, String str3, String str4, long j16, String str5, int i17, i iVar) {
        String str6;
        if ((i17 & 16) != 0) {
            String string = UUID.randomUUID().toString();
            o.f(string, "toString(...)");
            str6 = string;
        } else {
            str6 = str4;
        }
        this(i16, str, str2, str3, str6, (i17 & 32) != 0 ? System.currentTimeMillis() : j16, (i17 & 64) != 0 ? "" : str5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HandOff(Parcel source) {
        o.g(source, "source");
        int i16 = source.readInt();
        String string = source.readString();
        o.d(string);
        String string2 = source.readString();
        o.d(string2);
        String string3 = source.readString();
        o.d(string3);
        String string4 = source.readString();
        o.d(string4);
        long j16 = source.readLong();
        String string5 = source.readString();
        o.d(string5);
        this(i16, string, string2, string3, string4, j16, string5);
    }
}
