package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class n3 implements xp4.m3 {

    /* renamed from: a */
    public final /* synthetic */ o3 f88787a;

    public n3(o3 o3Var) {
        this.f88787a = o3Var;
    }

    @Override // xp4.m3
    public void a(int i16) {
        if (i16 == -2 || i16 == 1) {
            o3 o3Var = this.f88787a;
            ((ArrayList) o3Var.f88803p.f88749o).add(o3Var.f88794d);
            WeImageView weImageView = (WeImageView) o3Var.f88795e.get();
            TextView textView = (TextView) o3Var.f88796f.get();
            if (textView != null && weImageView != null) {
                textView.setText(R.string.d3f);
                textView.setTextColor(o3Var.f88803p.f88741d.getColor(R.color.afg));
                weImageView.setVisibility(8);
            }
            if (o3Var.f88797g.get() != null) {
                ((k3) o3Var.f88797g.get()).notifyDataSetChanged();
            }
        }
    }
}
