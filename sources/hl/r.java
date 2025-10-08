package hl;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.chatting.widget.ChattingSourceLineView;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.view.StretchFrameLayout;

/* loaded from: classes7.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public final View f262889a;

    /* renamed from: b, reason: collision with root package name */
    public MMTextView f262890b;

    /* renamed from: c, reason: collision with root package name */
    public StretchFrameLayout f262891c;

    /* renamed from: d, reason: collision with root package name */
    public MMTextView f262892d;

    /* renamed from: e, reason: collision with root package name */
    public ChattingSourceLineView f262893e;

    /* renamed from: f, reason: collision with root package name */
    public MMImageView f262894f;

    public r(View view) {
        this.f262889a = view;
    }

    public MMImageView a() {
        if (this.f262894f == null) {
            this.f262894f = (MMImageView) this.f262889a.findViewById(R.id.f43475o70);
        }
        return this.f262894f;
    }
}
