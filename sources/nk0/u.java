package nk0;

import com.google.protobuf.k8;
import com.google.protobuf.p9;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import org.json.JSONArray;
import org.json.JSONException;
import pk0.f0;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f312485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f312486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f312487f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f312488g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str, String str2, x xVar, di5.p pVar) {
        super(0);
        this.f312485d = str;
        this.f312486e = str2;
        this.f312487f = xVar;
        this.f312488g = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("setGestureRects viewId:");
        String viewId = this.f312485d;
        sb6.append(viewId);
        sb6.append(", rects:");
        String rects = this.f312486e;
        sb6.append(rects);
        m2.j("MicroMsg.MagicSclFrameSet.SCL", sb6.toString(), null);
        f0 f0Var = this.f312487f.f312496c;
        if (f0Var != null) {
            kotlin.jvm.internal.o.g(viewId, "viewId");
            kotlin.jvm.internal.o.g(rects, "rects");
            di5.p callback = this.f312488g;
            kotlin.jvm.internal.o.g(callback, "callback");
            pk0.g gVar = f0Var.f327880i.f327894q;
            if (gVar != null) {
                lk0.a0 a0Var = (lk0.a0) gVar;
                h0 h0Var = new h0();
                h0Var.f292782d = new ArrayList();
                try {
                    ys4.c.d(new JSONArray(rects), new lk0.y(h0Var));
                } catch (JSONException e16) {
                    m2.e("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "rects: " + rects + ", e: " + e16, null);
                }
                com.tencent.mm.flutter.plugin.proto.r builder = com.tencent.mm.flutter.plugin.proto.s.f64087h.toBuilder();
                builder.f64083d |= 1;
                builder.f64084e = viewId;
                builder.onChanged();
                Iterable iterable = (Iterable) h0Var.f292782d;
                p9 p9Var = builder.f64086g;
                if (p9Var == null) {
                    if ((builder.f64083d & 2) == 0) {
                        builder.f64085f = new ArrayList(builder.f64085f);
                        builder.f64083d |= 2;
                    }
                    com.google.protobuf.e.addAll(iterable, builder.f64085f);
                    builder.onChanged();
                } else {
                    p9Var.b(iterable);
                }
                com.tencent.mm.flutter.plugin.proto.s sVarBuildPartial = builder.buildPartial();
                if (!sVarBuildPartial.isInitialized()) {
                    throw com.google.protobuf.a.newUninitializedMessageException((k8) sVarBuildPartial);
                }
                a0Var.g("setGestureRects", sVarBuildPartial.toByteArray(), new lk0.z(callback));
            }
        }
        return oh5.f0.f319900a;
    }
}
