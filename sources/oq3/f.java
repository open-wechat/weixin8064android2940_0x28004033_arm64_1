package oq3;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightPlayImageView f321422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f321423e;

    public f(g gVar, SightPlayImageView sightPlayImageView, ViewGroup.LayoutParams layoutParams) {
        this.f321422d = sightPlayImageView;
        this.f321423e = layoutParams;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f321422d.setLayoutParams(this.f321423e);
    }
}
