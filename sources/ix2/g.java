package ix2;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.thumbplayer.api.TPOptionalID;
import rg0.j1;

/* loaded from: classes7.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public o9.i f274928a;

    /* renamed from: b, reason: collision with root package name */
    public View f274929b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f274930c;

    /* renamed from: d, reason: collision with root package name */
    public int f274931d;

    /* renamed from: e, reason: collision with root package name */
    public BottomSheetBehavior f274932e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f274933f;

    /* renamed from: g, reason: collision with root package name */
    public f f274934g;

    /* renamed from: h, reason: collision with root package name */
    public String f274935h;

    public g(Context context) {
        this.f274930c = context;
        this.f274929b = View.inflate(context, R.layout.bio, null);
        o9.i iVar = new o9.i(context, 0);
        this.f274928a = iVar;
        iVar.setContentView(this.f274929b);
        this.f274928a.setOnDismissListener(new c(this));
        this.f274933f = (TextView) this.f274929b.findViewById(R.id.ku_);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f274929b.getLayoutParams();
        layoutParams.height = is4.a.b(context, 250);
        this.f274929b.setLayoutParams(layoutParams);
        this.f274931d = is4.a.b(context, TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f274929b.getParent());
        this.f274932e = bottomSheetBehaviorY;
        if (bottomSheetBehaviorY != null) {
            bottomSheetBehaviorY.A(this.f274931d);
            this.f274932e.f26074p = false;
        }
        ((Button) this.f274929b.findViewById(R.id.khs)).setOnClickListener(new d(this));
        ((Button) this.f274929b.findViewById(R.id.b5i)).setOnClickListener(new e(this));
    }

    public void a() {
        String str = (String) j1.u().d().l(6, null);
        if (str == null || str.length() <= 0) {
            Context context = this.f274930c;
            tw4.e1.K(context, false, context.getString(R.string.fsf), context.getString(R.string.fsf), context.getString(R.string.fsg), context.getString(R.string.f46319sg), new a(this), new b(this), R.color.f36036su, R.color.f36036su);
            return;
        }
        this.f274935h = str;
        this.f274933f.setText(str);
        o9.i iVar = this.f274928a;
        if (iVar != null) {
            iVar.show();
        }
    }
}
