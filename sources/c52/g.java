package c52;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.pigeon.finder.FinderDislikeFlutterAPI;
import com.tencent.pigeon.finder.FinderDislikeNativeAPI;
import com.tencent.pigeon.finder.FinderDislikeReasonFetchResult;
import com.tencent.pigeon.finder.FinderHalfScreenCancelMode;
import com.tencent.pigeon.finder.FinderHalfScreenFlutterAPI;
import d05.z;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import ph5.d0;
import ph5.n0;
import wq4.cl4;
import wq4.dl4;

/* loaded from: classes2.dex */
public final class g implements FlutterPlugin, FinderDislikeNativeAPI {

    /* renamed from: d, reason: collision with root package name */
    public final Context f19630d;

    /* renamed from: e, reason: collision with root package name */
    public final long f19631e;

    /* renamed from: f, reason: collision with root package name */
    public final String f19632f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f19633g;

    /* renamed from: h, reason: collision with root package name */
    public FinderDislikeFlutterAPI f19634h;

    /* renamed from: i, reason: collision with root package name */
    public FinderDislikeReasonFetchResult f19635i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f19636m;

    public g(Context context, long j16, String objectNonceId, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        this.f19630d = context;
        this.f19631e = j16;
        this.f19632f = objectNonceId;
        this.f19633g = z16;
        this.f19635i = new FinderDislikeReasonFetchResult(true, false, null, 4, null);
        a20 a20Var = a20.f118939a;
        this.f19636m = ((Number) ((o32.g) ((oh5.n) a20.f119173p9).getValue()).p()).intValue() == 1;
    }

    public final void a() {
        FinderDislikeReasonFetchResult finderDislikeReasonFetchResult = new FinderDislikeReasonFetchResult(true, false, null, 4, null);
        this.f19635i = finderDislikeReasonFetchResult;
        FinderDislikeFlutterAPI finderDislikeFlutterAPI = this.f19634h;
        if (finderDislikeFlutterAPI != null) {
            finderDislikeFlutterAPI.updateDislikeReasonFetchResult(finderDislikeReasonFetchResult, f.f19629d);
        }
        q.f19659a.a(this.f19630d, this.f19631e, this.f19633g, new c(this), new d(this));
    }

    public final boolean b() {
        a();
        Context context = this.f19630d;
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sq2.g gVar = (sq2.g) zVar.a((AppCompatActivity) context).e(sq2.g.class);
        if (gVar == null) {
            m2.e("FinderFlutterDislikePlugin", "open dislike panel with activityCls:" + context.getClass(), null);
            return false;
        }
        e eVar = new e(this);
        FinderHalfScreenCancelMode finderHalfScreenCancelMode = FinderHalfScreenCancelMode.UNKNOWN;
        if (finderHalfScreenCancelMode != gVar.f357962i) {
            gVar.f357962i = finderHalfScreenCancelMode;
            Objects.toString(gVar.f357959f);
            FinderHalfScreenFlutterAPI finderHalfScreenFlutterAPI = gVar.f357959f;
            if (finderHalfScreenFlutterAPI != null) {
                finderHalfScreenFlutterAPI.onHalfScreenCancelModelUpdate(finderHalfScreenCancelMode, new sq2.a(gVar));
            }
        }
        FrameLayout frameLayout = new FrameLayout(gVar.getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setId(R.id.f41079eh4);
        new WeakReference(frameLayout);
        bo2.a aVar = new bo2.a();
        int iK = is4.a.k(gVar.getContext()) + oj.p(gVar.getContext());
        float fA = eo2.a.f222480a.a(gVar.getContext());
        Float fValueOf = Float.valueOf(0.5f);
        if (fValueOf != null) {
            fA = fValueOf.floatValue();
        }
        aVar.f17177d = fA * iK;
        aVar.f17185l = gVar.getContext().getResources().getColor(R.color.f35335f, null);
        Activity context2 = gVar.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        aVar.f17178e = new co2.g(context2, R.color.f35335f, 0, 0, false, false, 60, null);
        aVar.f17179f = new co2.c(frameLayout);
        Activity context3 = gVar.getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        aVar.f17180g = new co2.b(context3, false);
        aVar.a(new sq2.f(gVar));
        View viewFindViewById = gVar.findViewById(android.R.id.content);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        bo2.q qVarC = aVar.c((ViewGroup) viewFindViewById);
        qVarC.setOnInterceptTouch(new sq2.b(gVar, frameLayout));
        gVar.f357957d = new WeakReference(qVarC);
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(y0.a(b0.f293133a), null, null, new sq2.d(eVar, frameLayout, gVar, qVarC, null), 3, null);
        return true;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FinderDislikeNativeAPI.Companion companion = FinderDislikeNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderDislikeNativeAPI.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f19634h = new FinderDislikeFlutterAPI(binaryMessenger2, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FinderDislikeNativeAPI.Companion companion = FinderDislikeNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderDislikeNativeAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f19634h = null;
    }

    @Override // com.tencent.pigeon.finder.FinderDislikeNativeAPI
    public void retryFetchDislikeReasons() {
        a();
    }

    @Override // com.tencent.pigeon.finder.FinderDislikeNativeAPI
    public void submitFeedDislikeReasons(List selectedReasons) {
        kotlin.jvm.internal.o.g(selectedReasons, "selectedReasons");
        ArrayList<byte[]> arrayList = new ArrayList();
        Iterator it = selectedReasons.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((byte[]) next) != null) {
                arrayList.add(next);
            }
        }
        ArrayList<dl4> arrayList2 = new ArrayList(d0.q(arrayList, 10));
        for (byte[] bArr : arrayList) {
            dl4 dl4Var = new dl4();
            dl4Var.parseFrom(bArr);
            arrayList2.add(dl4Var);
        }
        StringBuilder sb6 = new StringBuilder("submitFeedDislikeReasons:");
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
        for (dl4 dl4Var2 : arrayList2) {
            arrayList3.add(dl4Var2.getInteger(0) + '-' + dl4Var2.getString(1));
        }
        sb6.append(n0.e0(arrayList3, ",", null, null, 0, null, null, 62, null));
        sb6.append(' ');
        m2.j("FinderFlutterDislikePlugin", sb6.toString(), null);
        ArrayList arrayList4 = new ArrayList(d0.q(arrayList2, 10));
        for (dl4 dl4Var3 : arrayList2) {
            cl4 cl4Var = new cl4();
            cl4Var.set(0, Integer.valueOf(dl4Var3.getInteger(0)));
            cl4Var.set(1, dl4Var3.getString(2));
            arrayList4.add(cl4Var);
        }
        q qVar = q.f19659a;
        qVar.b(this.f19630d, this.f19631e, this.f19632f, Boolean.valueOf(this.f19633g), arrayList4);
        if (this.f19636m) {
            return;
        }
        qVar.c(this.f19630d, this.f19631e, true);
    }
}
