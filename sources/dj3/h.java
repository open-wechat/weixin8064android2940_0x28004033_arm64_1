package dj3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.AudioWaveView;
import com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class h extends f {

    /* renamed from: d, reason: collision with root package name */
    public final View f211946d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f211947e;

    /* renamed from: f, reason: collision with root package name */
    public final MusicLrcView f211948f;

    /* renamed from: g, reason: collision with root package name */
    public final AudioWaveView f211949g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f211950h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f211951i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, View itemView) {
        super(mVar, itemView);
        o.g(itemView, "itemView");
        this.f211951i = mVar;
        View viewFindViewById = itemView.findViewById(R.id.noh);
        o.f(viewFindViewById, "findViewById(...)");
        this.f211946d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.noi);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f211947e = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.nos);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f211948f = (MusicLrcView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.f43814pg2);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f211949g = (AudioWaveView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.nog);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f211950h = (ImageView) viewFindViewById5;
    }

    @Override // dj3.f
    public void h(int i16, AudioCacheInfo info) {
        String str;
        o.g(info, "info");
        View view = this.itemView;
        Context context = view.getContext();
        m mVar = this.f211951i;
        view.setBackground(is4.a.i(context, mVar.f211961g));
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = is4.a.B(this.itemView.getContext()) - is4.a.b(this.itemView.getContext(), 80);
        }
        this.itemView.setEnabled(true);
        boolean z16 = i16 == mVar.f211959e;
        this.itemView.setSelected(z16);
        m2.j("MicroMsg.RecommendMusicAdapter", "LogStory: " + z16, null);
        AudioWaveView audioWaveView = this.f211949g;
        audioWaveView.setVisibility(0);
        ColorStateList colorStateListE = is4.a.e(this.itemView.getContext(), mVar.f211964m);
        o.f(colorStateListE, "getColorStateList(...)");
        audioWaveView.setColor(colorStateListE);
        audioWaveView.setShow(z16);
        Drawable drawableI = is4.a.i(this.itemView.getContext(), mVar.f211962h);
        ColorStateList colorStateListE2 = is4.a.e(this.itemView.getContext(), mVar.f211963i);
        WeImageView weImageView = this.f211947e;
        weImageView.setImageDrawable(drawableI);
        weImageView.setIconColor(colorStateListE2.getColorForState(weImageView.getDrawableState(), 0));
        weImageView.setVisibility(0);
        ColorStateList colorStateListE3 = is4.a.e(this.itemView.getContext(), mVar.f211965n);
        MusicLrcView musicLrcView = this.f211948f;
        musicLrcView.setTextColor(colorStateListE3);
        ArrayList arrayList = info.f146498g;
        if (arrayList == null || arrayList.isEmpty()) {
            if (info.f146499h.isEmpty()) {
                str = info.f146508t;
            } else {
                str = info.f146508t + " - " + x8.c1(info.f146499h, ",");
            }
            musicLrcView.setText(str);
            musicLrcView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            musicLrcView.setMarqueeRepeatLimit(-1);
            musicLrcView.d(false, -1);
        } else {
            musicLrcView.b(info.f146498g, null);
            musicLrcView.setEllipsize(null);
            musicLrcView.d(z16, -1);
        }
        musicLrcView.setVisibility(0);
        View view2 = this.f211946d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/adapter/RecommendMusicAdapter$RecommendMusicViewHolder", "update", "(ILcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/adapter/RecommendMusicAdapter$RecommendMusicViewHolder", "update", "(ILcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z17 = info.f146510v.length() > 0;
        ImageView imageView = this.f211950h;
        if (!z17) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            vu0.a.b().g(info.f146510v, imageView);
        }
    }
}
