package ny0;

import com.tencent.stubs.logger.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final List f315299a;

    /* renamed from: b, reason: collision with root package name */
    public final List f315300b;

    /* renamed from: c, reason: collision with root package name */
    public final long f315301c;

    /* renamed from: d, reason: collision with root package name */
    public final List f315302d;

    /* renamed from: e, reason: collision with root package name */
    public final String f315303e;

    /* renamed from: f, reason: collision with root package name */
    public final long f315304f;

    /* renamed from: g, reason: collision with root package name */
    public final long f315305g;

    /* renamed from: h, reason: collision with root package name */
    public final List f315306h;

    /* renamed from: i, reason: collision with root package name */
    public final List f315307i;

    public e(List list, List list2, long j16, List list3, String str, long j17, long j18, long j19, List list4, List list5) {
        this.f315306h = new ArrayList();
        this.f315307i = new ArrayList();
        this.f315299a = list;
        this.f315301c = j16;
        this.f315300b = list2;
        this.f315302d = list3;
        this.f315303e = str;
        this.f315304f = j17;
        this.f315305g = j18;
        this.f315306h = list4;
        this.f315307i = list5;
    }

    public void a() {
        try {
            List list = this.f315299a;
            if (list != null) {
                list.clear();
            }
        } catch (Exception e16) {
            Log.i("PatchApplyPlan", "oldFileUncompressionPlan, e = " + e16);
        }
        try {
            List list2 = this.f315300b;
            if (list2 != null) {
                list2.clear();
            }
        } catch (Exception e17) {
            Log.i("PatchApplyPlan", "deltaFriendlyNewFileRecompressionPlan, e = " + e17);
        }
        try {
            List list3 = this.f315302d;
            if (list3 != null) {
                list3.clear();
            }
        } catch (Exception e18) {
            Log.i("PatchApplyPlan", "deltaDescriptors, e = " + e18);
        }
        try {
            List list4 = this.f315306h;
            if (list4 != null) {
                list4.clear();
            }
        } catch (Exception e19) {
            Log.i("PatchApplyPlan", "newSameToUnCompass, e = " + e19);
        }
    }
}
