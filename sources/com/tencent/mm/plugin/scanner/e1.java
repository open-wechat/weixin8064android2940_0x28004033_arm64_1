package com.tencent.mm.plugin.scanner;

import android.content.Context;
import android.view.MenuItem;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import tw4.j4;

/* loaded from: classes6.dex */
public class e1 implements j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f149389a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanCodeSheetItemLogic f149390b;

    public e1(ScanCodeSheetItemLogic scanCodeSheetItemLogic, int i16) {
        this.f149390b = scanCodeSheetItemLogic;
        this.f149389a = i16;
    }

    @Override // tw4.j4
    public void a(ImageView imageView, ImageView imageView2, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        ScanCodeSheetItemLogic scanCodeSheetItemLogic = this.f149390b;
        if (itemId == 7) {
            Context context = scanCodeSheetItemLogic.f149309d;
            imageView.setImageDrawable(gk.e(context, R.raw.icons_outlined_translate, context.getResources().getColor(R.color.FG_0)));
            return;
        }
        if (menuItem.getItemId() == this.f149389a && scanCodeSheetItemLogic.f149310e != null) {
            wu0.f fVar = new wu0.f();
            fVar.f417282c = true;
            imageView.setBackground(null);
            imageView.setImageDrawable(null);
            int i16 = scanCodeSheetItemLogic.f149310e.f402357g;
            if (i16 == 4) {
                fVar.f417294o = R.raw.actionsheet_default_appbrand_icon;
                fVar.f417299t = true;
                vu0.a.b().h(scanCodeSheetItemLogic.f149310e.f402360m, imageView, fVar.a());
                return;
            }
            if (i16 == 3) {
                fVar.f417294o = R.raw.default_avatar_round;
                fVar.f417299t = true;
                vu0.a.b().h(scanCodeSheetItemLogic.f149310e.f402360m, imageView, fVar.a());
                return;
            }
            if (i16 == 1) {
                fVar.f417299t = true;
                fVar.f417300u = is4.a.b(scanCodeSheetItemLogic.f149309d, 4);
                fVar.f417294o = R.raw.default_avatar;
                vu0.a.b().h(scanCodeSheetItemLogic.f149310e.f402360m, imageView, fVar.a());
                return;
            }
            if (i16 == 2) {
                Context context2 = scanCodeSheetItemLogic.f149309d;
                imageView.setImageDrawable(gk.e(context2, R.raw.icons_outlined_group_detail, context2.getResources().getColor(R.color.FG_0)));
                return;
            }
            if (i16 == 7) {
                fVar.f417299t = true;
                fVar.f417300u = is4.a.b(scanCodeSheetItemLogic.f149309d, 4);
                fVar.f417294o = R.raw.default_avatar;
                vu0.a.b().h(scanCodeSheetItemLogic.f149310e.f402360m, imageView, fVar.a());
                return;
            }
            if (i16 == 6) {
                Context context3 = scanCodeSheetItemLogic.f149309d;
                imageView.setImageDrawable(gk.e(context3, R.raw.icons_outlined_wechatpay, context3.getResources().getColor(R.color.FG_0)));
            } else if (i16 == 5) {
                Context context4 = scanCodeSheetItemLogic.f149309d;
                imageView.setImageDrawable(gk.e(context4, R.raw.icons_outlined_pay_reward_code, context4.getResources().getColor(R.color.FG_0)));
            } else if (i16 == 9) {
                fVar.f417294o = R.raw.default_avatar_round;
                fVar.f417299t = true;
                vu0.a.b().h(scanCodeSheetItemLogic.f149310e.f402360m, imageView, fVar.a());
            }
        }
    }
}
