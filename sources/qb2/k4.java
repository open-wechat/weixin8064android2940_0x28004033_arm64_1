package qb2;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.a04;
import wq4.c22;
import wq4.ct0;
import wq4.lr1;
import wq4.rv1;
import wq4.y71;

/* loaded from: classes3.dex */
public final class k4 {
    public static final j4 A = new j4(null);
    public static final ConcurrentHashMap B = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public rv1 f334535a;

    /* renamed from: b, reason: collision with root package name */
    public lr1 f334536b;

    /* renamed from: c, reason: collision with root package name */
    public LinkedList f334537c;

    /* renamed from: d, reason: collision with root package name */
    public int f334538d;

    /* renamed from: e, reason: collision with root package name */
    public int f334539e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f334540f;

    /* renamed from: g, reason: collision with root package name */
    public int f334541g;

    /* renamed from: i, reason: collision with root package name */
    public int f334543i;

    /* renamed from: m, reason: collision with root package name */
    public int f334547m;

    /* renamed from: n, reason: collision with root package name */
    public y71 f334548n;

    /* renamed from: o, reason: collision with root package name */
    public String f334549o;

    /* renamed from: p, reason: collision with root package name */
    public FinderObject f334550p;

    /* renamed from: q, reason: collision with root package name */
    public ct0 f334551q;

    /* renamed from: r, reason: collision with root package name */
    public int f334552r;

    /* renamed from: u, reason: collision with root package name */
    public c22 f334555u;

    /* renamed from: v, reason: collision with root package name */
    public Bundle f334556v;

    /* renamed from: y, reason: collision with root package name */
    public long f334559y;

    /* renamed from: z, reason: collision with root package name */
    public a04 f334560z;

    /* renamed from: h, reason: collision with root package name */
    public int f334542h = -1;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f334544j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public int f334545k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f334546l = -1;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f334553s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final HashMap f334554t = new HashMap();

    /* renamed from: w, reason: collision with root package name */
    public String f334557w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f334558x = "";

    public final void a(Intent intent, long j16) {
        String stringExtra = intent != null ? intent.getStringExtra("key_enter_live_export_id") : null;
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            this.f334554t.put(Long.valueOf(j16), stringExtra);
        }
        ArrayList arrayList = this.f334553s;
        arrayList.clear();
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("key_enter_live_export_id_list") : null;
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
            return;
        }
        arrayList.addAll(stringArrayListExtra);
    }

    public final void b(Intent intent) {
        String stringExtra;
        int intExtra = intent != null ? intent.getIntExtra("key_enter_live_param_by_pass_type", 0) : 0;
        if (intent == null || (stringExtra = intent.getStringExtra("key_enter_live_param_by_pass_info")) == null) {
            stringExtra = "";
        }
        ct0 ct0Var = new ct0();
        ct0Var.set(0, Integer.valueOf(intExtra));
        ct0Var.set(1, com.tencent.mm.protobuf.g.c(stringExtra));
        this.f334551q = ct0Var;
    }

    public final void c(Intent intent) {
        int i16 = 1;
        if (intent != null && intent.hasExtra("key_enter_live_param_pull_more_type")) {
            this.f334546l = intent.getIntExtra("key_enter_live_param_pull_more_type", -1);
            return;
        }
        int intExtra = intent != null ? intent.getIntExtra("key_enter_live_param_visitor_enter_scene", 0) : 0;
        this.f334552r = intExtra;
        if (intExtra != 3 && intExtra != 4) {
            i16 = this.f334546l;
        }
        this.f334546l = i16;
    }

    public final LiveConfig d() {
        return (LiveConfig) ph5.n0.Y(this.f334544j, this.f334541g);
    }

    public String toString() {
        String string;
        String str;
        StringBuilder sb6 = new StringBuilder("FinderLiveConfig:");
        StringBuilder sb7 = new StringBuilder("[tabType:");
        sb7.append(this.f334542h);
        sb7.append(",commentScene:");
        sb7.append(this.f334543i);
        sb7.append(",curPos:");
        sb7.append(this.f334541g);
        sb7.append(",bindShop:false,nicknameOption:");
        sb7.append(this.f334557w);
        sb7.append(", dataList:");
        int size = this.f334544j.size();
        if (size <= 0) {
            string = "empty";
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("count:" + size + ' ');
            int i16 = 0;
            for (Object obj : this.f334544j) {
                int i17 = i16 + 1;
                String str2 = null;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                LiveConfig liveConfig = (LiveConfig) obj;
                StringBuilder sb8 = new StringBuilder("##live_");
                sb8.append(i16);
                sb8.append(":username:");
                sb8.append(liveConfig != null ? liveConfig.f64545m : null);
                sb8.append(",liveId:");
                sb8.append(liveConfig != null ? Long.valueOf(liveConfig.f64540e) : null);
                sb8.append(", nick:");
                sb8.append(liveConfig != null ? liveConfig.K : null);
                sb8.append(" desc:");
                sb8.append(liveConfig != null ? liveConfig.f64552t : null);
                sb8.append(" sessionBuffer:");
                sb8.append((liveConfig == null || (str = liveConfig.D) == null) ? null : ah0.v.d0(str, 0, 10));
                sb8.append("...,streamUrl:");
                if (liveConfig != null) {
                    str2 = liveConfig.f64548p;
                }
                sb8.append(str2);
                sb8.append(';');
                stringBuffer.append(sb8.toString());
                i16 = i17;
            }
            string = stringBuffer.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        sb7.append(string);
        sb7.append(",pullMoreType:");
        sb7.append(this.f334546l);
        sb6.append(sb7.toString());
        String string2 = sb6.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }
}
