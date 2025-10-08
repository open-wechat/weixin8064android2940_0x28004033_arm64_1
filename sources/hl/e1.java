package hl;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.MediaGalleryVideoSeekBar;

/* loaded from: classes3.dex */
public class e1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262598a;

    /* renamed from: b, reason: collision with root package name */
    public MediaGalleryVideoSeekBar f262599b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f262600c;

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f262601d;

    /* renamed from: e, reason: collision with root package name */
    public RelativeLayout f262602e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f262603f;

    public e1(View view) {
        this.f262598a = view;
    }

    public RelativeLayout a() {
        if (this.f262602e == null) {
            this.f262602e = (RelativeLayout) this.f262598a.findViewById(R.id.sfb);
        }
        return this.f262602e;
    }

    public MediaGalleryVideoSeekBar b() {
        if (this.f262599b == null) {
            this.f262599b = (MediaGalleryVideoSeekBar) this.f262598a.findViewById(R.id.mhc);
        }
        return this.f262599b;
    }
}
