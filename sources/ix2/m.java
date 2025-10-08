package ix2;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.picker.CustomDatePicker;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.Locale;

/* loaded from: classes13.dex */
public class m implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public o9.i f274947d;

    /* renamed from: e */
    public View f274948e;

    /* renamed from: f */
    public final Context f274949f;

    /* renamed from: g */
    public int f274950g;

    /* renamed from: h */
    public BottomSheetBehavior f274951h;

    /* renamed from: i */
    public CustomDatePicker f274952i;

    /* renamed from: m */
    public l f274953m;

    public m(Context context) {
        this.f274949f = context;
        View viewInflate = View.inflate(context, R.layout.bis, null);
        this.f274948e = viewInflate;
        this.f274952i = (CustomDatePicker) viewInflate.findViewById(R.id.cqo);
        ((Button) this.f274948e.findViewById(R.id.khs)).setOnClickListener(new h(this));
        ((Button) this.f274948e.findViewById(R.id.b5i)).setOnClickListener(new i(this));
        o9.i iVar = new o9.i(context, 0);
        this.f274947d = iVar;
        iVar.setContentView(this.f274948e);
        this.f274947d.setOnCancelListener(new j(this));
        this.f274947d.setOnDismissListener(new k(this));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f274948e.getLayoutParams();
        layoutParams.height = is4.a.b(context, e81.f.CTRL_INDEX);
        this.f274948e.setLayoutParams(layoutParams);
        this.f274950g = is4.a.b(context, TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f274948e.getParent());
        this.f274951h = bottomSheetBehaviorY;
        if (bottomSheetBehaviorY != null) {
            bottomSheetBehaviorY.A(this.f274950g);
            this.f274951h.f26074p = false;
        }
    }

    public static void a(m mVar, boolean z16, int i16, int i17, int i18) {
        l lVar = mVar.f274953m;
        if (lVar != null) {
            o0 o0Var = (o0) lVar;
            if (z16) {
                Locale locale = Locale.US;
                m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "group solitaire time :%s", String.format(locale, "%04d-%02d-%02d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)));
                p0 p0Var = o0Var.f274959a;
                GroupSolitatireEditUI groupSolitatireEditUI = p0Var.f274961d;
                String str = String.format(locale, "%04d/%02d/%02d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
                int i19 = GroupSolitatireEditUI.V;
                groupSolitatireEditUI.L6(str);
                p0Var.f274961d.P6(1);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
    }
}
