package qt2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.SelectAlbumPreviewFolderUI;

/* loaded from: classes10.dex */
public class f5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f339811d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f339812e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f339813f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f339814g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f339815h;

    /* renamed from: i, reason: collision with root package name */
    public final View f339816i;

    public f5(SelectAlbumPreviewFolderUI selectAlbumPreviewFolderUI, View view) {
        super(view);
        this.f339816i = view;
        this.f339811d = (ImageView) view.findViewById(R.id.ga8);
        this.f339813f = (TextView) view.findViewById(R.id.f41525ga2);
        this.f339812e = (ImageView) view.findViewById(R.id.ozf);
        this.f339814g = (TextView) view.findViewById(R.id.g_y);
        this.f339815h = (ImageView) view.findViewById(R.id.ga7);
    }
}
