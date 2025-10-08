package com.tencent.mm.plugin.voiceprint.ui;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class VoicePrintCreateFinishUI extends MMActivity {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f166143g = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f166144e = oh5.h.a(new a0(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f166145f = oh5.h.a(new e0(this));

    public final dp.d K6() {
        return (dp.d) ((oh5.n) this.f166144e).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4f;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackBtn(new d0(this), R.raw.actionbar_icon_dark_close);
        oj.p0(K6().f215241c.getPaint());
        oj.p0(K6().f215240b.getPaint());
        oj.p0(K6().f215242d.getPaint());
        K6().f215242d.setOnClickListener(new b0(this));
        K6().f215240b.setOnClickListener(new c0(this));
        switch (((Number) ((oh5.n) this.f166145f).getValue()).intValue()) {
            case 72:
                K6().f215241c.setText(getString(R.string.k9s));
                K6().f215240b.setVisibility(0);
                break;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                K6().f215241c.setText(getString(R.string.k9r));
                K6().f215240b.setVisibility(8);
                break;
            case 74:
            default:
                K6().f215241c.setVisibility(8);
                K6().f215240b.setVisibility(8);
                break;
            case 75:
                ImageView imageView = K6().f215243e;
                Drawable drawable = getDrawable(R.raw.icons_outlined_error);
                gk.f(drawable, getResources().getColor(R.color.Yellow_100));
                imageView.setBackground(drawable);
                K6().f215241c.setText(getString(R.string.k9z));
                K6().f215242d.setText(getString(R.string.k_0));
                K6().f215240b.setVisibility(8);
                break;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                ImageView imageView2 = K6().f215243e;
                Drawable drawable2 = getDrawable(R.raw.icons_outlined_error);
                gk.f(drawable2, getResources().getColor(R.color.Yellow_100));
                imageView2.setBackground(drawable2);
                K6().f215241c.setText(getString(R.string.k9v));
                K6().f215242d.setText(getString(R.string.f46425vi));
                K6().f215240b.setVisibility(8);
                break;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                ImageView imageView3 = K6().f215243e;
                Drawable drawable3 = getDrawable(R.raw.icons_outlined_error);
                gk.f(drawable3, getResources().getColor(R.color.Yellow_100));
                imageView3.setBackground(drawable3);
                K6().f215241c.setText(getString(R.string.k9w));
                K6().f215242d.setText(getString(R.string.f46425vi));
                K6().f215240b.setVisibility(8);
                break;
        }
    }
}
