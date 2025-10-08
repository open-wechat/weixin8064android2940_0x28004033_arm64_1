package gu2;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.base.MMClearEditText;

/* loaded from: classes9.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f256124a;

    /* renamed from: b, reason: collision with root package name */
    public final MMClearEditText f256125b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f256126c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f256127d;

    public d(LinearLayout linearLayout, MMClearEditText mMClearEditText, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, RecyclerView recyclerView) {
        this.f256124a = linearLayout;
        this.f256125b = mMClearEditText;
        this.f256126c = linearLayout2;
        this.f256127d = linearLayout3;
    }

    @Override // q5.a
    public View h() {
        return this.f256124a;
    }
}
