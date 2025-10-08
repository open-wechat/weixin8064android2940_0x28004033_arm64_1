package gy2;

import java.io.Serializable;

/* loaded from: classes9.dex */
public class b implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f257031d;

    /* renamed from: e, reason: collision with root package name */
    public int f257032e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f257033f;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("\nMMDIffPatchResult: \n");
        stringBuffer.append("isMMMergeSuccess:" + this.f257031d + "\n");
        stringBuffer.append("code:" + this.f257032e + "\n");
        stringBuffer.append("isAuto:" + this.f257033f + "\n");
        return stringBuffer.toString();
    }
}
