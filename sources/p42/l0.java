package p42;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RenderView f324299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f324300e;

    public l0(RenderView renderView, long j16) {
        this.f324299d = renderView;
        this.f324300e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RenderView renderView = this.f324299d;
        String strG = renderView.g();
        StringBuilder sb6 = new StringBuilder("[setRenderNodes](");
        sb6.append(renderView.hashCode());
        sb6.append(") ");
        ra ctrlInfo = renderView.getCtrlInfo();
        sb6.append(ctrlInfo != null ? ctrlInfo.field_tips_uuid : null);
        sb6.append(" path=");
        kr2 showInfo = renderView.getShowInfo();
        sb6.append(showInfo != null ? showInfo.f403377i : null);
        sb6.append(" render cost=");
        sb6.append(System.currentTimeMillis() - this.f324300e);
        sb6.append("ms maxWidth=");
        sb6.append(renderView.getWidth());
        sb6.append(" textMaxWidth=");
        TextView textView = (TextView) renderView.findViewById(R.id.f40741d52);
        sb6.append(textView != null ? Integer.valueOf(textView.getMaxWidth()) : null);
        m2.j(strG, sb6.toString(), null);
    }
}
