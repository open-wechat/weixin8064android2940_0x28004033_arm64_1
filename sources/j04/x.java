package j04;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMNumberCheckbox;

/* loaded from: classes.dex */
public final class x extends h3 {

    /* renamed from: d */
    public final oh5.g f275488d;

    /* renamed from: e */
    public final oh5.g f275489e;

    /* renamed from: f */
    public final oh5.g f275490f;

    /* renamed from: g */
    public final oh5.g f275491g;

    /* renamed from: h */
    public final oh5.g f275492h;

    /* renamed from: i */
    public final oh5.g f275493i;

    /* renamed from: m */
    public final oh5.g f275494m;

    /* renamed from: n */
    public final /* synthetic */ g0 f275495n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(g0 g0Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f275495n = g0Var;
        this.f275488d = oh5.h.a(new r(itemView));
        this.f275489e = oh5.h.a(new n(itemView));
        this.f275490f = oh5.h.a(new v(itemView));
        this.f275491g = oh5.h.a(new o(itemView));
        this.f275492h = oh5.h.a(new q(itemView));
        this.f275493i = oh5.h.a(new p(itemView));
        this.f275494m = oh5.h.a(new w(itemView));
    }

    public final MMNumberCheckbox h() {
        SnsMethodCalculate.markStartTimeMs("getCheckbox", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        Object value = ((oh5.n) this.f275489e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        MMNumberCheckbox mMNumberCheckbox = (MMNumberCheckbox) value;
        SnsMethodCalculate.markEndTimeMs("getCheckbox", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        return mMNumberCheckbox;
    }

    public final ImageView i() {
        SnsMethodCalculate.markStartTimeMs("getIvMaskType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        Object value = ((oh5.n) this.f275491g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        SnsMethodCalculate.markEndTimeMs("getIvMaskType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        return imageView;
    }

    public final ImageView j() {
        SnsMethodCalculate.markStartTimeMs("getIvPrivacy", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        Object value = ((oh5.n) this.f275492h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        SnsMethodCalculate.markEndTimeMs("getIvPrivacy", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        return imageView;
    }

    public final ImageView k() {
        SnsMethodCalculate.markStartTimeMs("getIvThumb", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        Object value = ((oh5.n) this.f275488d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        SnsMethodCalculate.markEndTimeMs("getIvThumb", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        return imageView;
    }

    public final TextView l() {
        SnsMethodCalculate.markStartTimeMs("getTvMaskDescription", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        Object value = ((oh5.n) this.f275490f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        TextView textView = (TextView) value;
        SnsMethodCalculate.markEndTimeMs("getTvMaskDescription", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        return textView;
    }
}
