package sq2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bd0.r1;
import bo2.q;
import bo2.r;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.pigeon.finder.FinderHalfScreenCancelMode;
import com.tencent.pigeon.finder.FinderHalfScreenFlutterAPI;
import com.tencent.pigeon.finder.FinderHalfScreenNativeAPI;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes2.dex */
public final class g extends UIComponent implements FlutterPlugin, FinderHalfScreenNativeAPI {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f357957d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f357958e;

    /* renamed from: f, reason: collision with root package name */
    public FinderHalfScreenFlutterAPI f357959f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f357960g;

    /* renamed from: h, reason: collision with root package name */
    public List f357961h;

    /* renamed from: i, reason: collision with root package name */
    public FinderHalfScreenCancelMode f357962i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f357961h = p0.f327427d;
        this.f357962i = FinderHalfScreenCancelMode.UNKNOWN;
    }

    @Override // com.tencent.pigeon.finder.FinderHalfScreenNativeAPI
    public void cancelHalfScreen(boolean z16) throws Resources.NotFoundException {
        q qVar;
        WeakReference weakReference = this.f357957d;
        if (weakReference == null || (qVar = (q) weakReference.get()) == null) {
            return;
        }
        FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FinderHalfScreenNativeAPI.Companion companion = FinderHalfScreenNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderHalfScreenNativeAPI.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f357959f = new FinderHalfScreenFlutterAPI(binaryMessenger2, null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        q qVar;
        q qVar2;
        WeakReference weakReference = this.f357957d;
        boolean z16 = false;
        if (weakReference != null && (qVar2 = (q) weakReference.get()) != null && qVar2.isDrawerOpen) {
            z16 = true;
        }
        if (!z16) {
            return super.onBackPressed();
        }
        WeakReference weakReference2 = this.f357957d;
        if (weakReference2 != null && (qVar = (q) weakReference2.get()) != null) {
            FinderDraggableLayout.b(qVar, false, r.f17219g, false, null, 13, null);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        r1 r1Var;
        FinderHalfScreenCancelMode finderHalfScreenCancelMode = FinderHalfScreenCancelMode.UNKNOWN;
        if (finderHalfScreenCancelMode != this.f357962i) {
            this.f357962i = finderHalfScreenCancelMode;
            Objects.toString(this.f357959f);
            FinderHalfScreenFlutterAPI finderHalfScreenFlutterAPI = this.f357959f;
            if (finderHalfScreenFlutterAPI != null) {
                finderHalfScreenFlutterAPI.onHalfScreenCancelModelUpdate(finderHalfScreenCancelMode, new a(this));
            }
        }
        WeakReference weakReference = this.f357958e;
        if (weakReference == null || (r1Var = (r1) weakReference.get()) == null) {
            return;
        }
        r1Var.a();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FinderHalfScreenNativeAPI.Companion companion = FinderHalfScreenNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderHalfScreenNativeAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f357959f = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        r1 r1Var;
        super.onFinished();
        FinderHalfScreenCancelMode finderHalfScreenCancelMode = FinderHalfScreenCancelMode.UNKNOWN;
        if (finderHalfScreenCancelMode != this.f357962i) {
            this.f357962i = finderHalfScreenCancelMode;
            Objects.toString(this.f357959f);
            FinderHalfScreenFlutterAPI finderHalfScreenFlutterAPI = this.f357959f;
            if (finderHalfScreenFlutterAPI != null) {
                finderHalfScreenFlutterAPI.onHalfScreenCancelModelUpdate(finderHalfScreenCancelMode, new a(this));
            }
        }
        WeakReference weakReference = this.f357958e;
        if (weakReference == null || (r1Var = (r1) weakReference.get()) == null) {
            return;
        }
        r1Var.a();
    }

    @Override // com.tencent.pigeon.finder.FinderHalfScreenNativeAPI
    public void updateDragPreventState(boolean z16) {
        this.f357960g = z16;
    }

    @Override // com.tencent.pigeon.finder.FinderHalfScreenNativeAPI
    public void updateHalfScreenContentHeight(double d16) {
        q qVar;
        WeakReference weakReference = this.f357957d;
        if (weakReference == null || (qVar = (q) weakReference.get()) == null) {
            return;
        }
        qVar.setExpandHeight(is4.a.a(getContext(), (float) d16) + qVar.getHeaderContainer().getHeight());
    }

    @Override // com.tencent.pigeon.finder.FinderHalfScreenNativeAPI
    public void updatePreventDragArea(List areas) {
        o.g(areas, "areas");
        this.f357961h = areas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f357961h = p0.f327427d;
        this.f357962i = FinderHalfScreenCancelMode.UNKNOWN;
    }
}
