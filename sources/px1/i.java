package px1;

import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class i implements rx1.f {

    /* renamed from: a, reason: collision with root package name */
    public final rx1.e f331685a;

    /* renamed from: b, reason: collision with root package name */
    public final String f331686b;

    /* renamed from: c, reason: collision with root package name */
    public final int f331687c;

    /* renamed from: d, reason: collision with root package name */
    public int f331688d;

    /* renamed from: h, reason: collision with root package name */
    public Class f331692h;

    /* renamed from: i, reason: collision with root package name */
    public Field f331693i;

    /* renamed from: j, reason: collision with root package name */
    public Field f331694j;

    /* renamed from: k, reason: collision with root package name */
    public Method f331695k;

    /* renamed from: l, reason: collision with root package name */
    public Field f331696l;

    /* renamed from: e, reason: collision with root package name */
    public int f331689e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f331690f = -1;

    /* renamed from: g, reason: collision with root package name */
    public String f331691g = "";

    /* renamed from: m, reason: collision with root package name */
    public int f331697m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f331698n = 0;

    public i(rx1.e eVar, String str) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        this.f331685a = eVar;
        this.f331686b = str;
        try {
            this.f331687c = ViewConfiguration.get(a3.f181960a).getScaledTouchSlop();
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSpeedChecker", e16, "init crash: %s", e16.getMessage());
        }
        String str2 = this.f331686b;
        if (!o.b(str2, "SnsTimelineUI")) {
            o.b(str2, "ChattingUIFragment");
            return;
        }
        try {
            this.f331692h = BaseTimeLineItem.BaseViewHolder.class;
            Field declaredField = BaseTimeLineItem.BaseViewHolder.class.getDeclaredField("timeLineObject");
            this.f331693i = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Field declaredField2 = TimeLineObject.class.getDeclaredField("Id");
            this.f331694j = declaredField2;
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
        } catch (Exception e17) {
            m2.n("HABBYGE-MALI.HellSpeedChecker", e17, "initSns crash-1: %s", e17.getMessage());
        }
        try {
            String str3 = SnsInfo.TABLEINDEXUSERNAME;
            Method declaredMethod = SnsInfo.class.getDeclaredMethod("getTimeLine", new Class[0]);
            this.f331695k = declaredMethod;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            Field declaredField3 = TimeLineObject.class.getDeclaredField("Id");
            this.f331696l = declaredField3;
            if (declaredField3 == null) {
                return;
            }
            declaredField3.setAccessible(true);
        } catch (Exception e18) {
            m2.n("HABBYGE-MALI.HellSpeedChecker", e18, "initSns crash-2: %s", e18.getMessage());
        }
    }

    @Override // rx1.f
    public void a(View view, int i16) {
        rx1.e eVar;
        if (view == null) {
            return;
        }
        this.f331688d = i16;
        if (i16 == 0 && (eVar = this.f331685a) != null) {
            eVar.a(view, i16, this.f331697m, this.f331698n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011f A[PHI: r5
  0x011f: PHI (r5v14 java.lang.String) = (r5v3 java.lang.String), (r5v21 java.lang.String) binds: [B:95:0x011e, B:74:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0128  */
    @Override // rx1.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.view.View r13, int r14, int r15) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: px1.i.b(android.view.View, int, int):void");
    }
}
