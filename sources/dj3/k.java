package dj3;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class k extends f {

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f211952d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f211953e;

    /* renamed from: f, reason: collision with root package name */
    public final MusicLrcView f211954f;

    /* renamed from: g, reason: collision with root package name */
    public final int f211955g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f211956h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, View itemView) {
        super(mVar, itemView);
        o.g(itemView, "itemView");
        this.f211956h = mVar;
        View viewFindViewById = itemView.findViewById(R.id.non);
        o.f(viewFindViewById, "findViewById(...)");
        this.f211952d = (WeImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.nop);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f211953e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.noo);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f211954f = (MusicLrcView) viewFindViewById3;
        this.f211955g = is4.a.d(itemView.getContext(), R.color.a9x);
    }

    @Override // dj3.f
    public void h(int i16, AudioCacheInfo info) {
        String str;
        o.g(info, "info");
        m mVar = this.f211956h;
        boolean z16 = i16 == mVar.f211959e;
        this.itemView.setSelected(z16);
        Drawable drawableI = is4.a.i(this.itemView.getContext(), mVar.f211962h);
        ColorStateList colorStateListE = is4.a.e(this.itemView.getContext(), R.color.f36349a75);
        WeImageView weImageView = this.f211952d;
        weImageView.setImageDrawable(drawableI);
        weImageView.setIconColor(colorStateListE.getColorForState(weImageView.getDrawableState(), 0));
        if (info.f146499h.isEmpty()) {
            str = info.f146508t;
        } else {
            str = info.f146508t + " - " + x8.c1(info.f146499h, ",");
        }
        this.f211953e.setText(MusicLrcView.f146811o.a(str, mVar.f211960f, this.f211955g));
        ArrayList arrayList = info.f146498g;
        String str2 = mVar.f211960f;
        MusicLrcView musicLrcView = this.f211954f;
        musicLrcView.b(arrayList, str2);
        musicLrcView.d(z16, -1);
        View viewFindViewById = this.itemView.findViewById(R.id.nom);
        if (viewFindViewById != null) {
            viewFindViewById.setTag(R.id.e5q, str);
        }
    }
}
