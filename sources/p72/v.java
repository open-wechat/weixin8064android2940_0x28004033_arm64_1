package p72;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import n70.a0;
import tw4.u7;

/* loaded from: classes.dex */
public final class v implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShellView f325642a;

    public v(ShellView shellView) {
        this.f325642a = shellView;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        ShellView shellView = this.f325642a;
        u7.i(shellView.getContext(), shellView.getContext().getResources().getString(R.string.e1i), R.raw.icons_filled_done);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        ShellView shellView = this.f325642a;
        u7.i(shellView.getContext(), shellView.getContext().getResources().getString(R.string.e1h), R.raw.icons_filled_close);
    }
}
