package il2;

import android.app.Activity;
import android.view.View;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.f80;
import com.tencent.mm.plugin.finder.viewmodel.component.v70;
import com.tencent.mm.plugin.finder.viewmodel.component.w70;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.pigeon.finder.FinderTingEntryFlutterAPI;
import com.tencent.pigeon.finder.FinderTingEntryNativeAPI;
import fk2.x1;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a implements FlutterPlugin, FinderTingEntryNativeAPI {

    /* renamed from: d */
    public final WeakReference f270820d;

    public a(WeakReference delegate) {
        o.g(delegate, "delegate");
        this.f270820d = delegate;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FinderTingEntryNativeAPI.Companion companion = FinderTingEntryNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderTingEntryNativeAPI.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        new FinderTingEntryFlutterAPI(binaryMessenger2, null, 2, null);
    }

    @Override // com.tencent.pigeon.finder.FinderTingEntryNativeAPI
    public void onClickClose() {
        f80 f80Var;
        WeakReference weakReference;
        s0 s0Var;
        BaseFinderFeed baseFinderFeed;
        w70 w70VarJ3;
        b bVar = (b) this.f270820d.get();
        if (bVar == null || (weakReference = (f80Var = (f80) bVar).f126322f) == null || (s0Var = (s0) weakReference.get()) == null || (baseFinderFeed = f80Var.f126321e) == null || (w70VarJ3 = f80Var.J3(baseFinderFeed)) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onClickClose, feedId = ");
        BaseFinderFeed baseFinderFeed2 = w70VarJ3.f128163a;
        sb6.append(f80Var.C3(baseFinderFeed2.getItemId()));
        sb6.append('}');
        m2.j("Finder.FinderTingEntryUIC", sb6.toString(), null);
        f80Var.E3(s0Var, w70VarJ3, true);
        f80Var.I3(baseFinderFeed2, v70.f128076f);
        x1 x1Var = x1.f230685a;
        View itemView = s0Var.itemView;
        o.f(itemView, "itemView");
        x1.j(x1Var, itemView, "listen_page_thumbnail", "view_clk", true, f80Var.D3(baseFinderFeed2), null, 32, null);
    }

    @Override // com.tencent.pigeon.finder.FinderTingEntryNativeAPI
    public void onClickJump() {
        f80 f80Var;
        WeakReference weakReference;
        s0 s0Var;
        BaseFinderFeed baseFinderFeed;
        w70 w70VarJ3;
        b bVar = (b) this.f270820d.get();
        if (bVar == null || (weakReference = (f80Var = (f80) bVar).f126322f) == null || (s0Var = (s0) weakReference.get()) == null || (baseFinderFeed = f80Var.f126321e) == null || (w70VarJ3 = f80Var.J3(baseFinderFeed)) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onClickJump, feedId = ");
        BaseFinderFeed baseFinderFeed2 = w70VarJ3.f128163a;
        sb6.append(f80Var.C3(baseFinderFeed2.getItemId()));
        sb6.append('}');
        m2.j("Finder.FinderTingEntryUIC", sb6.toString(), null);
        f80Var.F3(baseFinderFeed2);
        x1 x1Var = x1.f230685a;
        View itemView = s0Var.itemView;
        o.f(itemView, "itemView");
        x1.j(x1Var, itemView, "finder_enter_sleep", "view_clk", true, f80Var.D3(baseFinderFeed2), null, 32, null);
    }

    @Override // com.tencent.pigeon.finder.FinderTingEntryNativeAPI
    public void onClickRemindJump() {
        f80 f80Var;
        WeakReference weakReference;
        s0 s0Var;
        BaseFinderFeed baseFinderFeed;
        w70 w70VarJ3;
        b bVar = (b) this.f270820d.get();
        if (bVar == null || (weakReference = (f80Var = (f80) bVar).f126322f) == null || (s0Var = (s0) weakReference.get()) == null || (baseFinderFeed = f80Var.f126321e) == null || (w70VarJ3 = f80Var.J3(baseFinderFeed)) == null) {
            return;
        }
        BaseFinderFeed baseFinderFeed2 = w70VarJ3.f128163a;
        f80Var.f126328o = baseFinderFeed2.getItemId();
        f80Var.f126320d = f80Var.B3();
        Activity context = f80Var.getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.d(R.string.nta);
        b4Var.c();
        m2.j("Finder.FinderTingEntryUIC", "onClickRemind, feedId = " + f80Var.C3(baseFinderFeed2.getItemId()) + '}', null);
        x1 x1Var = x1.f230685a;
        View itemView = s0Var.itemView;
        o.f(itemView, "itemView");
        x1.j(x1Var, itemView, "finder_exit_remind", "view_clk", true, f80Var.D3(baseFinderFeed2), null, 32, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FinderTingEntryNativeAPI.Companion companion = FinderTingEntryNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderTingEntryNativeAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }
}
