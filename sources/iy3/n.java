package iy3;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.QDisFadeImageView;
import y45.i2;

/* loaded from: classes4.dex */
public class n extends h3 {

    /* renamed from: d */
    public final QDisFadeImageView f275139d;

    /* renamed from: e */
    public final ImageView f275140e;

    /* renamed from: f */
    public final /* synthetic */ p f275141f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, View view) {
        super(view);
        this.f275141f = pVar;
        this.f275139d = null;
        this.f275140e = null;
        QDisFadeImageView qDisFadeImageView = (QDisFadeImageView) view.findViewById(R.id.n6_);
        this.f275139d = qDisFadeImageView;
        ImageView imageView = (ImageView) view.findViewById(R.id.n6a);
        this.f275140e = imageView;
        imageView.setImageDrawable(imageView.getContext().getResources().getDrawable(R.raw.shortvideo_play_btn));
        qDisFadeImageView.setScaleType(i2.CENTER_CROP);
        qDisFadeImageView.setOnClickListener(new m(this, pVar));
    }
}
