package vh3;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ViewGroup;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.autogen.mmdata.rpt.SightVideoLogStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.recordvideo.plugin.parent.DirectSendPhotoPluginLayout;
import com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout;
import com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;
import com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import rd5.t0;
import uh3.y;
import yi3.j;

/* loaded from: classes13.dex */
public final class h implements y {

    /* renamed from: l, reason: collision with root package name */
    public static final b f381799l = new b(null);

    /* renamed from: a, reason: collision with root package name */
    public final Context f381800a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f381801b;

    /* renamed from: c, reason: collision with root package name */
    public final RecordConfigProvider f381802c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f381803d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f381804e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f381805f;

    /* renamed from: g, reason: collision with root package name */
    public BasePluginLayout f381806g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f381807h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f381808i;

    /* renamed from: j, reason: collision with root package name */
    public int f381809j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f381810k;

    public h(Context context, ViewGroup root, RecordConfigProvider provider, int i16, Bundle bundle) {
        o.g(context, "context");
        o.g(root, "root");
        o.g(provider, "provider");
        this.f381800a = context;
        this.f381801b = root;
        this.f381802c = provider;
        this.f381803d = bundle;
        SparseArray sparseArray = new SparseArray();
        this.f381804e = sparseArray;
        this.f381805f = Collections.synchronizedMap(new HashMap());
        this.f381809j = -2;
        m2.j("MicroMsg.RecordUIRouter", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        sparseArray.put(0, RecordPluginLayout.class);
        if (provider.S) {
            sparseArray.put(1, DirectSendPhotoPluginLayout.class);
        } else {
            sparseArray.put(1, EditPhotoPluginLayout.class);
        }
        sparseArray.put(2, EditorVideoPluginLayoutNew.class);
        sparseArray.put(5, WebviewScreenShotPluginLayout.class);
        HashMap map = provider.P;
        o.d(map);
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                StringBuilder sb6 = new StringBuilder("add route key:");
                Object key = entry.getKey();
                o.e(key, "null cannot be cast to non-null type kotlin.Int");
                sb6.append(((Integer) key).intValue());
                sb6.append(" value:");
                sb6.append(entry.getValue());
                m2.j("MicroMsg.RecordUIRouter", sb6.toString(), null);
                SparseArray sparseArray2 = this.f381804e;
                Object key2 = entry.getKey();
                o.e(key2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) key2).intValue();
                Object value = entry.getValue();
                o.e(value, "null cannot be cast to non-null type kotlin.String");
                sparseArray2.put(iIntValue, Class.forName((String) value));
            }
        }
        j.f437087a.l(SystemClock.elapsedRealtime());
        SparseArray routeMap = this.f381804e;
        o.g(routeMap, "routeMap");
        m2.j("MicroMsg.VideoWidgetReporter", "setRouterMap", null);
        StringBuilder sb7 = new StringBuilder("{");
        int size = routeMap.size();
        for (int i17 = 0; i17 < size; i17++) {
            sb7.append(((Class) routeMap.valueAt(i17)).getSimpleName());
            sb7.append("#");
        }
        sb7.append("}");
        SightVideoLogStruct sightVideoLogStruct = j.f437088b;
        sightVideoLogStruct.f57471f = sightVideoLogStruct.b("RouterMap", sb7.toString(), true);
        if (i16 == 0) {
            this.f381807h = true;
            Object obj = this.f381804e.get(0);
            o.f(obj, "get(...)");
            c(0, (Class) obj, true);
        }
        m2.j("MicroMsg.RecordUIRouter", "setEnableRecordPage " + this.f381807h, null);
    }

    public final void b() {
        Map viewMap = this.f381805f;
        o.f(viewMap, "viewMap");
        Iterator it = viewMap.entrySet().iterator();
        while (it.hasNext()) {
            ((BasePluginLayout) ((Map.Entry) it.next()).getValue()).w();
        }
    }

    public final synchronized void c(int i16, Class cls, boolean z16) {
        try {
            Object objNewInstance = cls.getConstructor(Context.class, AttributeSet.class).newInstance(this.f381800a, null);
            o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout");
            BasePluginLayout basePluginLayout = (BasePluginLayout) objNewInstance;
            m2.j("MicroMsg.RecordUIRouter", "loadViewFromClass key:" + i16 + " name:" + basePluginLayout.getClass().getName(), null);
            basePluginLayout.n(this, this.f381802c, this.f381803d);
            this.f381805f.put(Integer.valueOf(i16), basePluginLayout);
            this.f381801b.addView(basePluginLayout, new ViewGroup.LayoutParams(-1, -1));
            if (!z16) {
                basePluginLayout.setVisibility(8);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.RecordUIRouter", e16, "", new Object[0]);
        }
    }

    public final void d() {
        Map viewMap = this.f381805f;
        o.f(viewMap, "viewMap");
        Iterator it = viewMap.entrySet().iterator();
        while (it.hasNext()) {
            ((BasePluginLayout) ((Map.Entry) it.next()).getValue()).o();
        }
    }

    public void e(int i16, fn0.b bVar) {
        if (this.f381808i) {
            m2.j("MicroMsg.RecordUIRouter", "isFinishing toWhere:" + i16 + "  MediaCaptureInfo:" + bVar, null);
            return;
        }
        int iA = f381799l.a(i16, bVar != null ? bVar.f231933k : null, bVar != null ? bVar.f231934l : null);
        m2.j("MicroMsg.RecordUIRouter", "toWhere:" + i16 + " real:" + iA + " current:" + this.f381809j + " MediaCaptureInfo:" + bVar, null);
        if (iA == this.f381809j) {
            return;
        }
        this.f381809j = iA;
        this.f381810k = true;
        ((t0) t0.f344539d).B(new g(iA, this, bVar, i16));
    }
}
