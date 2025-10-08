package pw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import java.util.List;
import wq4.q84;

/* loaded from: classes4.dex */
public class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f331545a;

    /* renamed from: b, reason: collision with root package name */
    public String f331546b;

    /* renamed from: c, reason: collision with root package name */
    public int f331547c;

    public q0(q84 q84Var) {
        LinkedList linkedList = new LinkedList();
        this.f331545a = linkedList;
        linkedList.add(q84Var);
    }

    public int a() {
        SnsMethodCalculate.markStartTimeMs("getDecodeType", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
        int i16 = this.f331547c;
        SnsMethodCalculate.markEndTimeMs("getDecodeType", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
        return i16;
    }

    public List b() {
        SnsMethodCalculate.markStartTimeMs("getMediaList", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
        SnsMethodCalculate.markEndTimeMs("getMediaList", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
        return this.f331545a;
    }

    public String c() {
        SnsMethodCalculate.markStartTimeMs("getRequestId", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
        String str = this.f331546b;
        SnsMethodCalculate.markEndTimeMs("getRequestId", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
        return str;
    }

    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDecodeType", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
        this.f331547c = i16;
        SnsMethodCalculate.markEndTimeMs("setDecodeType", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
    }

    public void e(String str) {
        SnsMethodCalculate.markStartTimeMs("setRequestId", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
        this.f331546b = str;
        SnsMethodCalculate.markEndTimeMs("setRequestId", "com.tencent.mm.plugin.sns.data.SnsDecodeElment");
    }

    public q0(List list) {
        this.f331545a = new LinkedList();
        this.f331545a = list;
    }
}
