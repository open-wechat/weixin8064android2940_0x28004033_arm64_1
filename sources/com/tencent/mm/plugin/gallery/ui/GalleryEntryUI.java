package com.tencent.mm.plugin.gallery.ui;

import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u8;
import com.tencent.mm.sdk.platformtools.x8;
import ft2.p0;
import java.util.ArrayList;
import m45.d;
import m45.h;
import tw4.a;
import tw4.f;
import wn4.b;

@a(7)
/* loaded from: classes10.dex */
public final class GalleryEntryUI extends HellActivity {

    /* renamed from: e, reason: collision with root package name */
    public int f130158e;

    /* renamed from: f, reason: collision with root package name */
    public int f130159f;

    /* renamed from: d, reason: collision with root package name */
    public boolean f130157d = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f130160g = false;

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = intent == null ? "" : intent.toString();
        m2.j("MicroMsg.GalleryEntryUI", "on activity result, requestCode %d resultCode %d, data:%s", objArr);
        if (this.f130160g) {
            f.c(this, null);
        }
        if (i17 != -1) {
            if (i17 == 0) {
                setResult(0);
            } else if (i17 == 1) {
                setResult(1);
            }
        } else if (intent == null) {
            return;
        } else {
            setResult(-1, intent);
        }
        finish();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.GalleryEntryUI", "on create", null);
        super.onCreate(bundle);
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.GalleryEntryUI", "checktask onCreate:%s#0x%x task:%s", "GalleryEntryUI", numValueOf, new u8(this));
        this.f130158e = getIntent().getIntExtra("query_source_type", 3);
        this.f130159f = getIntent().getIntExtra("query_media_type", 1);
        m2.j("MicroMsg.GalleryEntryUI", "query souce: " + this.f130158e + ", queryType: " + this.f130159f, null);
        p0.j().g(this.f130159f);
        p0.j().f233543f = this.f130158e;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.f130157d = true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.GalleryEntryUI", "on resume, init %B", Boolean.valueOf(this.f130157d));
        super.onResume();
        if (this.f130157d) {
            return;
        }
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.GalleryEntryUI", "doRedirect %s", new c4());
        Intent intent = getIntent();
        if (intent.getBooleanExtra("preview_image", false)) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("preview_image_list");
            Intent intent2 = new Intent(this, (Class<?>) ImagePreviewUI.class);
            intent2.addFlags(67108864);
            intent2.putExtra("max_select_count", intent.getIntExtra("max_select_count", 9));
            intent2.putExtra("query_source_type", this.f130158e);
            intent2.putExtra("isPreviewPhoto", intent.getBooleanExtra("isPreviewPhoto", false));
            intent2.putExtra("preview_image", intent.getBooleanExtra("preview_image", false));
            intent2.putExtra("key_force_hide_edit_image_button", getIntent().getBooleanExtra("key_force_hide_edit_image_button", false));
            intent2.putExtra("key_force_show_raw_image_button", getIntent().getBooleanExtra("key_force_show_raw_image_button", false));
            intent2.putExtra("key_is_raw_image_button_disable", getIntent().getBooleanExtra("key_is_raw_image_button_disable", false));
            Object objA = d.a(getIntent(), "key_quote_extcommon");
            if (objA instanceof b) {
                d.b(intent2, "key_quote_extcommon", objA, new h());
            }
            String stringExtra = getIntent().getStringExtra("GalleryUI_FromUser");
            String stringExtra2 = getIntent().getStringExtra("GalleryUI_ToUser");
            if (!x8.K0(stringExtra)) {
                intent2.putExtra("GalleryUI_FromUser", stringExtra);
            }
            if (!x8.K0(stringExtra2)) {
                intent2.putExtra("GalleryUI_ToUser", stringExtra2);
            }
            intent2.putStringArrayListExtra("preview_image_list", stringArrayListExtra);
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("preview_image_media_id_list");
            if (stringArrayListExtra2 != null) {
                intent2.putStringArrayListExtra("preview_image_media_id_list", stringArrayListExtra2);
            }
            intent2.putExtra("Gallery_LivePhoto_Auto_Enable", intent.getBooleanExtra("Gallery_LivePhoto_Auto_Enable", true));
            intent2.putExtra("key_from_c2c_recently_quickly_send", intent.getBooleanExtra("key_from_c2c_recently_quickly_send", false));
            startActivityForResult(intent2, 1);
        } else {
            intent.setClass(this, AlbumPreviewUI.class);
            if (intent.getBooleanExtra("is_multi_tab_with_record", false)) {
                intent.setClass(this, MediaTabAlbumUI.class);
            }
            if (intent.getBooleanExtra("need_to_clear_top", true)) {
                intent.addFlags(67108864);
            }
            String stringExtra3 = intent.getStringExtra("album_business_by_real_scene");
            if (stringExtra3 != null) {
                m2.j("MicroMsg.GalleryEntryUI", "liteapp business scene:%s", stringExtra3);
                intent.putExtra("album_business_by_real_scene", stringExtra3);
            }
            intent.putExtra("key_edit_text_color", getIntent().getStringExtra("key_edit_text_color"));
            intent.putExtra("key_force_preview_on_confirm", getIntent().getBooleanExtra("key_force_preview_on_confirm", false));
            intent.putExtra("send_btn_string", getIntent().getStringExtra("send_btn_string"));
            intent.putExtra("max_select_count", getIntent().getIntExtra("max_select_count", 9));
            intent.putExtra("GalleryUI_FromUser", getIntent().getStringExtra("GalleryUI_FromUser"));
            intent.putExtra("GalleryUI_ToUser", getIntent().getStringExtra("GalleryUI_ToUser"));
            intent.putExtra("key_send_raw_image", getIntent().getBooleanExtra("key_send_raw_image", false));
            intent.putExtra("key_force_hide_edit_image_button", getIntent().getBooleanExtra("key_force_hide_edit_image_button", false));
            intent.putExtra("key_force_show_raw_image_button", getIntent().getBooleanExtra("key_force_show_raw_image_button", false));
            intent.putExtra("key_is_raw_image_button_disable", getIntent().getBooleanExtra("key_is_raw_image_button_disable", false));
            intent.putExtra("GalleryUI_SkipVideoSizeLimit", getIntent().getBooleanExtra("GalleryUI_SkipVideoSizeLimit", false));
            intent.putExtra("album_business_tag", getIntent().getStringExtra("album_business_tag"));
            intent.putExtra("album_video_max_duration", getIntent().getIntExtra("album_video_max_duration", 10));
            intent.putExtra("album_video_min_duration", getIntent().getIntExtra("album_video_min_duration", 0));
            intent.putExtra("album_template_info", getIntent().getByteArrayExtra("album_template_info"));
            startActivityForResult(intent, 0);
            if (intent.hasExtra("liteAppUuid")) {
                overridePendingTransition(R.anim.f34723e0, R.anim.f34573p);
            }
        }
        this.f130157d = true;
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i16) {
        super.startActivityForResult(intent, i16);
        int i17 = this.f130158e;
        if (i17 == 8 || i17 == 7 || i17 == 43) {
            TypedArray typedArrayObtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowIsTranslucent});
            try {
                if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
                    f.b(this);
                    this.f130160g = true;
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
