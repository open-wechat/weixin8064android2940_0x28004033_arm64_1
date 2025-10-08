package rv2;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.media.GameLocalGalleryView;

/* loaded from: classes6.dex */
public class j1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final ImageView f349850d;

    /* renamed from: e */
    public final ImageView f349851e;

    /* renamed from: f */
    public final RelativeLayout f349852f;

    /* renamed from: g */
    public final TextView f349853g;

    /* renamed from: h */
    public final CheckBox f349854h;

    /* renamed from: i */
    public final View f349855i;

    /* renamed from: m */
    public final ImageView f349856m;

    /* renamed from: n */
    public final ImageView f349857n;

    public j1(GameLocalGalleryView gameLocalGalleryView, View view) {
        super(view);
        this.f349850d = (ImageView) view.findViewById(R.id.je6);
        this.f349851e = (ImageView) view.findViewById(R.id.jec);
        this.f349852f = (RelativeLayout) view.findViewById(R.id.ozf);
        this.f349853g = (TextView) view.findViewById(R.id.ozh);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.jdh);
        this.f349854h = checkBox;
        View viewFindViewById = view.findViewById(R.id.jdi);
        this.f349855i = viewFindViewById;
        ImageView imageView = (ImageView) view.findViewById(R.id.je0);
        this.f349856m = imageView;
        viewFindViewById.setTag(R.id.jdh, checkBox);
        viewFindViewById.setTag(R.id.je0, imageView);
        this.f349857n = (ImageView) view.findViewById(R.id.d6i);
    }
}
