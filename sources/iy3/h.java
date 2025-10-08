package iy3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h extends h3 {

    /* renamed from: m */
    public static final /* synthetic */ int f275111m = 0;

    /* renamed from: d */
    public final p f275112d;

    /* renamed from: e */
    public final TextView f275113e;

    /* renamed from: f */
    public final TextView f275114f;

    /* renamed from: g */
    public final RecyclerView f275115g;

    /* renamed from: h */
    public final GridLayoutManager f275116h;

    /* renamed from: i */
    public final /* synthetic */ i f275117i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, View view) {
        super(view);
        this.f275117i = iVar;
        this.f275112d = null;
        this.f275113e = null;
        this.f275114f = null;
        this.f275115g = null;
        this.f275116h = null;
        TextView textView = (TextView) view.findViewById(R.id.n67);
        this.f275113e = textView;
        textView.setTextSize(0, i.w(iVar).getResources().getDimension(R.dimen.q));
        TextView textView2 = (TextView) view.findViewById(R.id.n6d);
        this.f275114f = textView2;
        textView2.setTextSize(0, i.w(iVar).getResources().getDimension(R.dimen.q));
        this.f275115g = (RecyclerView) view.findViewById(R.id.n6c);
        this.f275116h = new GridLayoutManager(i.w(iVar), 3);
        p pVar = new p();
        this.f275112d = pVar;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        l lVar = iVar.f275130s;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        SnsMethodCalculate.markStartTimeMs("setOnGridItemClickListener", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        pVar.f275145e = lVar;
        SnsMethodCalculate.markEndTimeMs("setOnGridItemClickListener", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
    }
}
