package rc2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import zk2.r6;

/* loaded from: classes3.dex */
public final class m2 extends r6 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f344257d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f344258e;

    /* renamed from: f, reason: collision with root package name */
    public final String f344259f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f344260g;

    /* renamed from: h, reason: collision with root package name */
    public final View f344261h;

    public m2(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f344257d = root;
        this.f344258e = basePlugin;
        this.f344259f = "FinderLiveVisitorBottomFolderWidget";
        this.f344260g = (ImageView) root.findViewById(R.id.rm6);
        this.f344261h = root.findViewById(R.id.f41185rm5);
        root.setOnClickListener(new k2(this));
    }

    @Override // zk2.r6
    public View i() {
        return this.f344261h;
    }

    @Override // zk2.r6
    public ImageView j() {
        ImageView imageView = this.f344260g;
        kotlin.jvm.internal.o.f(imageView, "imageView");
        return imageView;
    }
}
