package com.tencent.mm.plugin.webview.ui.tools;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.eclipsesource.mmv8.Platform;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.ArrayList;

@tw4.a(3)
/* loaded from: classes.dex */
public class OpenFileChooserUI extends MMActivity {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f173572w = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f173573e;

    /* renamed from: f, reason: collision with root package name */
    public int f173574f;

    /* renamed from: g, reason: collision with root package name */
    public int f173575g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f173576h;

    /* renamed from: i, reason: collision with root package name */
    public int f173577i;

    /* renamed from: m, reason: collision with root package name */
    public int f173578m;

    /* renamed from: n, reason: collision with root package name */
    public int f173579n;

    /* renamed from: o, reason: collision with root package name */
    public String f173580o;

    /* renamed from: p, reason: collision with root package name */
    public String f173581p;

    /* renamed from: q, reason: collision with root package name */
    public String f173582q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f173583r;

    /* renamed from: s, reason: collision with root package name */
    public ProgressDialog f173584s = null;

    /* renamed from: t, reason: collision with root package name */
    public boolean f173585t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f173586u = false;

    /* renamed from: v, reason: collision with root package name */
    public DialogInterface.OnCancelListener f173587v = null;

    public static void K6(OpenFileChooserUI openFileChooserUI, String str) {
        com.tencent.mm.vfs.r6 r6Var;
        if (openFileChooserUI.f173579n == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "don't need thumb image", null);
            return;
        }
        if (TextUtils.isEmpty(openFileChooserUI.f173581p)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "thumbFilePath is empty!", null);
            r6Var = null;
        } else {
            r6Var = new com.tencent.mm.vfs.r6(openFileChooserUI.f173581p);
        }
        if (r6Var != null && r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "file is exist!, path:%s", openFileChooserUI.f173581p);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "file == null or file not exist for path:%s!", openFileChooserUI.f173581p);
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        String strSubstring2 = (TextUtils.isEmpty(strSubstring) || !strSubstring.contains(".")) ? null : strSubstring.substring(0, strSubstring.lastIndexOf("."));
        if (TextUtils.isEmpty(strSubstring2)) {
            openFileChooserUI.f173581p = openFileChooserUI.P6() + ("microMsg_" + System.currentTimeMillis()) + ".jpeg";
        } else if (openFileChooserUI.P6() == null || !openFileChooserUI.P6().endsWith("/")) {
            openFileChooserUI.f173581p = openFileChooserUI.P6() + "/" + strSubstring2 + ".jpeg";
        } else {
            openFileChooserUI.f173581p = openFileChooserUI.P6() + strSubstring2 + ".jpeg";
        }
        com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(openFileChooserUI.f173581p);
        String str3 = z7VarA2.f199965f;
        if (str3 != null) {
            String strK2 = com.tencent.mm.vfs.e8.k(str3, false, false);
            if (!str3.equals(strK2)) {
                z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "file is exist for path:%s!", openFileChooserUI.f173581p);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "file not exist for path:%s!", openFileChooserUI.f173581p);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "create new thumb path:%s!", openFileChooserUI.f173581p);
        Bitmap bitmapZ = com.tencent.mm.sdk.platformtools.x.z(str, 1, -1);
        if (bitmapZ == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "createVideoThumbnail bitmap fail for path:%s!", openFileChooserUI.f173581p);
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(ThumbnailUtils.extractThumbnail(bitmapZ, q51.w1.CTRL_INDEX, 400, 2), 30, Bitmap.CompressFormat.JPEG, openFileChooserUI.f173581p, true);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "saveBitmapToImage exist IOException:" + e16.getMessage(), null);
        }
    }

    public static String L6(OpenFileChooserUI openFileChooserUI) {
        if (TextUtils.isEmpty(openFileChooserUI.f173581p)) {
            return "";
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(openFileChooserUI.f173581p);
        webViewJSSDKFileItemD.f172705f = openFileChooserUI.f173581p;
        webViewJSSDKFileItemD.f172716t = true;
        webViewJSSDKFileItemD.f172710n = 1;
        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
        return webViewJSSDKFileItemD.f172704e;
    }

    public final void M6(Intent intent) {
        String stringExtra = getIntent().getStringExtra("key_liteapp_business_scene");
        if (stringExtra != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "liteapp business scene:%s", stringExtra);
            intent.putExtra("album_business_by_real_scene", stringExtra);
        }
    }

    public final void N6(String str) {
        O6(str, Platform.UNKNOWN);
    }

    public final void O6(String str, String str2) {
        this.f173587v = new w(this);
        this.f173584s = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.l6d), true, true, this.f173587v);
        rg0.j1.e().j(new e0(this, str, str2));
    }

    public final String P6() {
        com.tencent.mm.vfs.r7 r7Var = com.tencent.mm.vfs.q7.f199827a;
        com.tencent.mm.vfs.r6 r6VarI0 = vj0.b.i0("OpenFileChooserUI");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        String strO = r6VarI0.o();
        return !strO.endsWith("/") ? strO.concat("/") : strO;
    }

    public final SightParams Q6(int i16) {
        String str = "microMsg_" + System.currentTimeMillis();
        this.f173580o = P6() + str + ".mp4";
        this.f173581p = P6() + str + ".jpeg";
        int intExtra = getIntent().getIntExtra("key_pick_local_media_duration", 60);
        SightParams sightParams = new SightParams(3, 1);
        sightParams.f140015e = this.f173577i != 16 ? 2 : 1;
        sightParams.f140014d = i16;
        if (sightParams.f140016f == null) {
            sightParams.f140016f = new VideoTransPara();
        }
        sightParams.f140016f.f66757h = intExtra;
        sightParams.a(str, this.f173580o, this.f173581p, P6() + String.format("%s%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), "jpg"));
        return sightParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R6() {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.OpenFileChooserUI.R6():void");
    }

    public final boolean S6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "avaiableMem = %d", Long.valueOf(com.tencent.mm.sdk.platformtools.x8.w(this)));
        return com.tencent.mm.sdk.platformtools.x8.w(this) > 200;
    }

    public final boolean T6(String str) {
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "video thumb file path is null", null);
            return false;
        }
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "thumbFilePath:%s", str);
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "video thumb file is exist", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "video thumb file is not exist", null);
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_pick_local_media_show_memory_warning", this.f173585t);
            setResult(i17, intent2);
            finish();
        }
        switch (i16) {
            case 1:
            case 3:
                wi4.a.a(new n0(this, intent, i17));
                break;
            case 2:
                j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                Context applicationContext = getContext().getApplicationContext();
                String strP6 = P6();
                ((i70.e) oVar).getClass();
                String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strP6);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "take photo, result[%s]", strB);
                    Intent intent3 = new Intent();
                    intent3.putExtra("key_send_raw_image", this.f173576h);
                    intent3.putExtra("max_select_count", this.f173573e);
                    intent3.putExtra("query_source_type", this.f173574f);
                    ArrayList<String> arrayList = new ArrayList<>(1);
                    arrayList.add(strB);
                    intent3.putStringArrayListExtra("preview_image_list", arrayList);
                    intent3.putExtra("preview_image", true);
                    intent3.addFlags(67108864);
                    oq4.l.n(this, "gallery", ".ui.GalleryEntryUI", intent3, 3);
                    break;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenFileChooserUI", "take photo, but result is null", null);
                    setResult(-2, intent);
                    finish();
                    break;
                }
            case 4:
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_video_list");
                if (stringArrayListExtra != null && stringArrayListExtra.size() != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "REQUEST_CODE_GALLERY_VIDEO", null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "videoFilePath:%s", stringArrayListExtra.get(0));
                    if (this.f173579n == 1 && !T6(this.f173581p)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "video thumb file is not exist", null);
                    }
                    N6(stringArrayListExtra.get(0));
                    break;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "choose video failed, path is null", null);
                    setResult(1);
                    finish();
                    break;
                }
                break;
            case 5:
                com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(this.f173580o);
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = com.tencent.mm.vfs.e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "REQUEST_CODE_TAKE_VIDEO, file not exist : %s", this.f173580o);
                    setResult(1);
                    finish();
                    break;
                } else {
                    N6(this.f173580o);
                    break;
                }
            case 6:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "REQUEST_CODE_TAKE_SIGHT_VIDEO", null);
                if (intent != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "data is valid!", null);
                    SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
                    if (sightCaptureResult != null) {
                        String str2 = sightCaptureResult.f140006g;
                        this.f173580o = str2;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "videoFilePath:%s", str2);
                        if (!T6(this.f173581p)) {
                            String str3 = sightCaptureResult.f140007h;
                            if (T6(str3)) {
                                this.f173581p = str3;
                            }
                        }
                        com.tencent.mm.vfs.r6 r6Var = !TextUtils.isEmpty(this.f173580o) ? new com.tencent.mm.vfs.r6(this.f173580o) : null;
                        if (r6Var != null && r6Var.m()) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "video file is exist! path:%s", this.f173580o);
                            N6(this.f173580o);
                            break;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "video file is not exist! path:%s", this.f173580o);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "sight capture result is null!", null);
                        setResult(1);
                        finish();
                        break;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "data is null!", null);
                setResult(1);
                finish();
                break;
            case 7:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "REQUEST_CODE_TAKE_MEDIA_CAMERA", null);
                if (intent != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "data is valid!", null);
                    SightCaptureResult sightCaptureResult2 = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
                    if (sightCaptureResult2 != null) {
                        if (!sightCaptureResult2.f140004e) {
                            String str4 = sightCaptureResult2.f140006g;
                            this.f173580o = str4;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "videoFilePath:%s", str4);
                            if (!T6(this.f173581p)) {
                                String str5 = sightCaptureResult2.f140007h;
                                if (T6(str5)) {
                                    this.f173581p = str5;
                                }
                            }
                            com.tencent.mm.vfs.r6 r6Var2 = !TextUtils.isEmpty(this.f173580o) ? new com.tencent.mm.vfs.r6(this.f173580o) : null;
                            if (r6Var2 != null && r6Var2.m()) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "video file is exist! path:%s", this.f173580o);
                                N6(this.f173580o);
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "video file is not exist! path:%s", this.f173580o);
                            }
                        } else {
                            String str6 = sightCaptureResult2.f140012p;
                            Intent intent4 = new Intent();
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                                com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(str6);
                                String str7 = z7VarA2.f199965f;
                                if (str7 != null) {
                                    String strK2 = com.tencent.mm.vfs.e8.k(str7, false, false);
                                    if (!str7.equals(strK2)) {
                                        z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                                    }
                                }
                                com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
                                if (!(z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false)) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "picture filePath is not nil, but couldn't access the picture! The reason might be no permissions! path:%s", str6);
                                    intent4.putExtra("key_pick_local_pic_fail_reason", "can't have access to the image!");
                                    setResult(1, intent4);
                                    finish();
                                    break;
                                } else {
                                    wi4.a.a(new u(this, str6, intent4, i17));
                                    break;
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "picture_picturePath file is not exist! path:%s", str6);
                                intent4.putExtra("key_pick_local_pic_fail_reason", "can't get the image's filePath!");
                                setResult(1, intent4);
                                finish();
                                break;
                            }
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "sight capture result is null!", null);
                        setResult(1);
                        finish();
                        break;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "data is null!", null);
                setResult(1);
                finish();
                break;
            case 8:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "REQUEST_CODE_TAKE_MEDIA_LOCAL", null);
                ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_select_video_list");
                if (stringArrayListExtra2 != null && stringArrayListExtra2.size() > 0) {
                    N6(stringArrayListExtra2.get(0));
                    break;
                } else {
                    ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("CropImage_OutputPath_List");
                    boolean booleanExtra = intent.getBooleanExtra("CropImage_Compress_Img", true);
                    ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_select_multi_pic_item");
                    if (stringArrayListExtra3 != null || parcelableArrayListExtra != null) {
                        wi4.a.a(new v(this, parcelableArrayListExtra, booleanExtra, stringArrayListExtra3, i17));
                        break;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "chosen is null", null);
                        setResult(1);
                        finish();
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "onBusinessPermissionDenied", null);
        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).cb(yt4.g0.R);
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_pic_fail_reason", "onBusinessPermissionDenied");
        setResult(1, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionGranted(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "onBusinessPermissionGranted!", null);
        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).cb(yt4.g0.R);
        R6();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014e  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 957
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.OpenFileChooserUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ProgressDialog progressDialog = this.f173584s;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f173584s.dismiss();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 16) {
            return;
        }
        if (iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.f46319sg), false, new m0(this), null);
            return;
        }
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        AppCompatActivity context = getContext();
        String strP6 = P6();
        String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.k(context, strP6, str, 2);
    }
}
