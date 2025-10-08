package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class e3 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f5427a;

    /* renamed from: b, reason: collision with root package name */
    public final View f5428b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f5429c;

    /* renamed from: d, reason: collision with root package name */
    public final WindowManager.LayoutParams f5430d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f5431e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f5432f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f5433g;

    public e3(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f5430d = layoutParams;
        this.f5431e = new Rect();
        this.f5432f = new int[2];
        this.f5433g = new int[2];
        this.f5427a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44000b5, (ViewGroup) null);
        this.f5428b = viewInflate;
        this.f5429c = (TextView) viewInflate.findViewById(R.id.ji9);
        layoutParams.setTitle(e3.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.f49448k;
        layoutParams.flags = 24;
    }
}
