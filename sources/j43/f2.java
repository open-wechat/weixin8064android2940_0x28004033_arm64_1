package j43;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import nt0.n8;
import pp2.f5;
import pp2.w9;

/* loaded from: classes7.dex */
public class f2 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f276675a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f276676b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276677c;

    public f2(MassSendMsgUI massSendMsgUI, int i16, Intent intent) {
        this.f276677c = massSendMsgUI;
        this.f276675a = i16;
        this.f276676b = intent;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        int i16 = MassSendMsgUI.f139763w;
        MassSendMsgUI massSendMsgUI = this.f276677c;
        massSendMsgUI.getClass();
        int i17 = this.f276675a;
        Intent intent = this.f276676b;
        switch (i17) {
            case 1:
                if (intent != null) {
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_video_list");
                    if (!(stringArrayListExtra != null && stringArrayListExtra.size() == 1)) {
                        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("CropImage_OutputPath_List");
                        if (stringArrayListExtra2 != null && stringArrayListExtra2.size() >= 1) {
                            Intent intent2 = new Intent();
                            intent2.putExtra("CropImage_OutputPath", stringArrayListExtra2.get(0));
                            intent2.putExtra("CropImage_Compress_Img", intent.getBooleanExtra("CropImage_Compress_Img", true));
                            massSendMsgUI.M6(intent2);
                            break;
                        }
                    } else {
                        String str = stringArrayListExtra.get(0);
                        Intent intent3 = new Intent();
                        intent3.setData(Uri.parse("file://" + str));
                        massSendMsgUI.S6(intent3);
                        break;
                    }
                }
                break;
            case 2:
                j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                Context applicationContext = massSendMsgUI.getApplicationContext();
                String strA = h43.f0.a();
                ((i70.e) oVar).getClass();
                String strB = g7.b(applicationContext, intent, strA);
                massSendMsgUI.f139769m = strB;
                if (strB != null) {
                    Intent intent4 = new Intent();
                    intent4.putExtra("CropImageMode", 4);
                    intent4.putExtra("CropImage_Filter", true);
                    intent4.putExtra("CropImage_ImgPath", massSendMsgUI.f139769m);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.m(massSendMsgUI.getContext(), intent4, 4);
                    break;
                }
                break;
            case 3:
            default:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendMsgUI", "onActivityResult: not found this requestCode", null);
                break;
            case 4:
                massSendMsgUI.M6(intent);
                break;
            case 5:
                massSendMsgUI.N6(intent);
                break;
            case 6:
                massSendMsgUI.S6(intent);
                break;
            case 7:
                if (intent != null) {
                    if (!intent.getBooleanExtra("from_record", false)) {
                        massSendMsgUI.S6(intent);
                        break;
                    } else {
                        massSendMsgUI.N6(intent);
                        break;
                    }
                }
                break;
            case 8:
                SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
                if (sightCaptureResult != null) {
                    if (!sightCaptureResult.f140004e) {
                        String str2 = sightCaptureResult.f140007h;
                        String str3 = sightCaptureResult.f140006g;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "video path %s thumb path ", str3, str2);
                        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, sightCaptureResult.f140008i, true);
                        if (!str3.equals(strCb)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "filepath not videopath and move it %s %s", str3, strCb);
                            w6.x(str3, strCb);
                        }
                        massSendMsgUI.R6(sightCaptureResult.f140008i, sightCaptureResult.f140010n);
                        break;
                    } else {
                        String str4 = sightCaptureResult.f140012p;
                        if (!x8.K0(str4)) {
                            try {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "doSendChattingImage, path: %s", str4);
                                h43.y yVarE0 = h43.k0.da().e0(str4, massSendMsgUI.f139765f, ((ArrayList) massSendMsgUI.f139764e).size(), 0);
                                if (yVarE0 != null) {
                                    h43.g0 g0Var = new h43.g0(yVarE0, massSendMsgUI.f139775s, 0);
                                    n8.e().g(g0Var);
                                    massSendMsgUI.f139773q = tw4.e1.P(massSendMsgUI.getContext(), massSendMsgUI.getString(R.string.f46545yv), massSendMsgUI.getString(R.string.iin), true, true, new h1(massSendMsgUI, g0Var));
                                    break;
                                } else {
                                    break;
                                }
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendMsgUI", "doSendChattingImage error: %s", e16.getMessage());
                                return;
                            }
                        }
                    }
                }
                break;
            case 9:
                CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO");
                intent.putExtra("K_SEGMENTVIDEOPATH", captureDataManager$CaptureVideoNormalModel.f146447e);
                intent.putExtra("KSEGMENTVIDEOTHUMBPATH", captureDataManager$CaptureVideoNormalModel.f146448f);
                if (!captureDataManager$CaptureVideoNormalModel.f146450h.booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "video path %s thumb path ", captureDataManager$CaptureVideoNormalModel.f146447e, captureDataManager$CaptureVideoNormalModel.f146448f);
                    String strR = w6.r(captureDataManager$CaptureVideoNormalModel.f146447e);
                    String strCb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, strR, true);
                    if (!captureDataManager$CaptureVideoNormalModel.f146447e.equals(strCb2)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "filepath not videopath and move it %s %s", captureDataManager$CaptureVideoNormalModel.f146447e, strCb2);
                        w6.x(captureDataManager$CaptureVideoNormalModel.f146447e, strCb2);
                    }
                    massSendMsgUI.R6(strR, (int) (captureDataManager$CaptureVideoNormalModel.f146449g.longValue() / 1000));
                    break;
                } else {
                    String str5 = captureDataManager$CaptureVideoNormalModel.f146448f;
                    if (!x8.K0(str5)) {
                        try {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "doSendChattingImage, path: %s", str5);
                            h43.y yVarE02 = h43.k0.da().e0(str5, massSendMsgUI.f139765f, ((ArrayList) massSendMsgUI.f139764e).size(), 0);
                            if (yVarE02 != null) {
                                h43.g0 g0Var2 = new h43.g0(yVarE02, massSendMsgUI.f139775s, 0);
                                n8.e().g(g0Var2);
                                massSendMsgUI.f139773q = tw4.e1.P(massSendMsgUI.getContext(), massSendMsgUI.getString(R.string.f46545yv), massSendMsgUI.getString(R.string.iin), true, true, new g1(massSendMsgUI, g0Var2));
                                break;
                            } else {
                                break;
                            }
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendMsgUI", "doSendChattingImage error: %s", e17.getMessage());
                            return;
                        }
                    }
                }
                break;
            case 10:
                byte[] byteArrayExtra = intent.getByteArrayExtra("SELECT_OBJECT");
                FinderObject finderObject = new FinderObject();
                try {
                    finderObject.parseFrom(byteArrayExtra);
                    u uVar = massSendMsgUI.f139777u;
                    uVar.getClass();
                    ((dz0.w6) ((f5) bv4.n0.c(f5.class))).getClass();
                    String strT = rn0.q.t(((f12.m2) ((w9) bv4.n0.c(w9.class))).c(r7.k(r7.f97042a, FinderItem.Companion.a(finderObject, finderObject.getObjectType()), false, null, 4, null)), null, null);
                    h43.y yVar = new h43.y();
                    yVar.f259053m = uVar.f276773g;
                    yVar.f259054n = uVar.f276774h.size();
                    yVar.f259051h = strT;
                    yVar.f259055o = 49;
                    yVar.f259058r = strT.getBytes().length;
                    h43.g0 g0Var3 = new h43.g0(yVar, uVar.f276775i, 0);
                    n8.e().g(g0Var3);
                    MassSendMsgUI massSendMsgUI2 = uVar.f276767a;
                    uVar.f276772f = tw4.e1.P(massSendMsgUI2, massSendMsgUI2.getString(R.string.f46545yv), massSendMsgUI2.getString(R.string.iin), true, true, new i(uVar, g0Var3));
                    break;
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MassSendMsgUI", e18, "", new Object[0]);
                    return;
                }
        }
    }
}
