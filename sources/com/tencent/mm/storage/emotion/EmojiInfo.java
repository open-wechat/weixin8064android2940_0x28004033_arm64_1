package com.tencent.mm.storage.emotion;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.api.EmotionStrategyInfo;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.decode.MMGIFJNIFactory;
import com.tencent.mm.plugin.gif.v;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import gl.r2;
import gz.g;
import ht4.e0;
import java.io.IOException;
import java.io.InputStream;
import lq.s;
import nt1.e;
import rp.a;
import ru1.m;
import uu4.i;
import vj.b7;
import vj.c7;
import vj0.b;
import wq4.ze0;

/* loaded from: classes10.dex */
public class EmojiInfo extends r2 implements IEmojiInfo, Parcelable {

    /* renamed from: r2 */
    public final String f183367r2;

    /* renamed from: s2 */
    public String f183368s2;

    /* renamed from: t2 */
    public String f183369t2;

    /* renamed from: u2 */
    public int f183370u2;

    /* renamed from: v2 */
    public int f183371v2;

    /* renamed from: w2 */
    public String f183372w2;

    /* renamed from: x2 */
    public String f183373x2;

    /* renamed from: y2 */
    public EmotionStrategyInfo f183374y2;

    /* renamed from: z2 */
    public static final e0 f183366z2 = r2.initAutoDBInfo(EmojiInfo.class);
    public static final Parcelable.Creator<EmojiInfo> CREATOR = new i();

    public EmojiInfo() {
        this.f183371v2 = 2;
        this.f183367r2 = s.f299225a.c();
        reset();
    }

    public static boolean F0(int i16) {
        return i16 == 50 || i16 == 49;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String A0() {
        return this.field_tpurl;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int B0() {
        return this.f183370u2;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String C0() {
        return this.field_meanings;
    }

    public boolean D0() {
        return this.field_groupId.equalsIgnoreCase("com.tencent.xin.emoticon.tuzki2");
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public boolean D1() {
        int i16 = this.field_type;
        return i16 == 2 || i16 == 10;
    }

    public boolean E0() {
        if (m.m(this.field_md5)) {
            return true;
        }
        String strI0 = i0();
        if (x8.K0(strI0)) {
            return false;
        }
        return w6.k(strI0);
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String E1() {
        return this.f183372w2;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String F1() {
        return this.f183373x2;
    }

    public boolean G0() {
        return getMd5().length() == 32;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public boolean H0() {
        int i16;
        if (m.m(this.field_md5) || (i16 = this.field_catalog) == 18 || i16 == 50 || i16 == 49) {
            return true;
        }
        String strX0 = X0();
        if (x8.K0(strX0)) {
            return false;
        }
        r6 r6Var = new r6(strX0);
        boolean z16 = r6Var.m() && r6Var.z() > 0;
        if (z16) {
            return z16;
        }
        StringBuilder sb6 = new StringBuilder();
        String str = this.f183367r2;
        sb6.append(str);
        sb6.append(this.field_md5);
        if (w6.l(sb6.toString()) <= 0) {
            return z16;
        }
        w6.c(str + this.field_md5, strX0);
        return r6Var.m() && r6Var.z() > 0;
    }

    public boolean I0() {
        return (!x8.K0(this.field_app_id) || x8.K0(this.field_groupId) || this.field_groupId.equals(String.valueOf(18)) || this.field_groupId.equals(String.valueOf(17)) || this.field_groupId.equals(String.valueOf(81)) || this.field_groupId.equals(String.valueOf(65)) || this.field_groupId.equals("capture")) ? false : true;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String I1() {
        return this.field_lensId;
    }

    public byte[] J0(int i16, int i17) throws IOException {
        InputStream inputStreamA = null;
        if (i16 < 0 || i17 < 0) {
            return null;
        }
        int i18 = this.field_catalog;
        if (i18 == 17 || i18 == 50 || i18 == 49) {
            try {
                try {
                    inputStreamA = e.a(a3.f181960a, getName());
                    inputStreamA.skip(i16);
                    byte[] bArr = new byte[i17];
                    inputStreamA.read(bArr, 0, i17);
                    try {
                        inputStreamA.close();
                    } catch (IOException e16) {
                        boolean z16 = x8.f182599a;
                        m2.e("MicroMsg.emoji.EmojiInfo", "exception:%s", c4.c(e16));
                    }
                    return bArr;
                } catch (IOException e17) {
                    boolean z17 = x8.f182599a;
                    m2.e("MicroMsg.emoji.EmojiInfo", "exception:%s", c4.c(e17));
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (IOException e18) {
                            m2.e("MicroMsg.emoji.EmojiInfo", "exception:%s", c4.c(e18));
                        }
                    }
                }
            } catch (Throwable th6) {
                if (inputStreamA != null) {
                    try {
                        inputStreamA.close();
                    } catch (IOException e19) {
                        boolean z18 = x8.f182599a;
                        m2.e("MicroMsg.emoji.EmojiInfo", "exception:%s", c4.c(e19));
                    }
                }
                throw th6;
            }
        }
        return w6.O(X0(), this.field_start, i17);
    }

    public void K0(String str) {
        this.field_activityid = str;
    }

    public void L0(int i16) {
        this.field_reserved4 = i16;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String M() {
        return this.field_thumbUrl;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String N0() {
        return this.field_md5;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public boolean N1() {
        int i16 = this.field_catalog;
        return i16 == 50 || i16 == 49 || i16 == 18;
    }

    public void O0(int i16) {
        this.field_catalog = i16;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String O1() {
        return this.field_encrypturl;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String P() {
        return this.f183369t2;
    }

    public void P0(String str) {
        this.field_groupId = str;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String Q() {
        return this.field_activityid;
    }

    public void Q0(int i16) {
        this.field_idx = i16;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String Q1() {
        return this.field_linkId;
    }

    public void R0(String str) {
        this.field_md5 = str;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int R1() {
        return this.field_reserved4;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public void S() {
        int i16 = this.field_catalog;
        if (i16 == 50 || i16 == 49) {
            return;
        }
        String strX0 = X0();
        if (x8.K0(strX0)) {
            return;
        }
        r6 r6Var = new r6(strX0);
        if (r6Var.m()) {
            r6Var.l();
        }
    }

    public void S0(String str) {
        this.field_name = str;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public boolean S1() {
        int i16 = this.field_catalog;
        if (i16 == 50 || i16 == 49) {
            return true;
        }
        String strX0 = X0();
        if (x8.K0(strX0)) {
            return false;
        }
        z7 z7VarA = z7.a(strX0);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public void T0(String str, String str2) {
        this.f183374y2 = new EmotionStrategyInfo(str, str2);
    }

    public void V0(int i16) {
        this.field_size = i16;
    }

    public void W0(int i16) {
        this.field_temp = i16;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String X() {
        return this.field_custom_meaning;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String X0() {
        if (x8.K0(this.field_groupId) && x8.K0(this.field_md5)) {
            m2.s("MicroMsg.emoji.EmojiInfo", "[cpan] get icon path failed. product id and md5 are null.", null);
            return null;
        }
        if (x8.K0(this.field_md5)) {
            return null;
        }
        boolean zK0 = x8.K0(this.field_groupId);
        String str = this.f183367r2;
        if (!zK0 && !x8.D0(this.field_groupId, "capture")) {
            str = str + this.field_groupId + "/";
        }
        w6.v(str);
        return str + this.field_md5;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String Y() {
        return this.field_app_id;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public void a1(int i16) {
        this.field_start = i16;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String b0() {
        if (x8.K0(this.field_md5)) {
            m2.s("MicroMsg.emoji.EmojiInfo", "[cpan] get icon path failed. product id and md5 are null.", null);
            return null;
        }
        String str = this.f183367r2 + "decrypt/";
        String str2 = str + this.field_md5;
        if (!w6.k(str2) && w6.k(X0())) {
            m2.j("MicroMsg.emoji.EmojiInfo", "getDecryptPath decrypt %s", this.field_md5);
            byte[] bArrC = a.f().c(this);
            if (bArrC != null) {
                w6.v(str);
                w6.T(str2, bArrC, 0, bArrC.length);
            }
        }
        return str2;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public synchronized Bitmap c0(Context context) {
        return y0(context, true);
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String d0() {
        return this.field_externUrl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof EmojiInfo) && ((EmojiInfo) obj).getMd5().equalsIgnoreCase(this.field_md5);
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public synchronized Bitmap g0(Context context, int i16) {
        int i17;
        int i18 = this.field_catalog;
        int height = 0;
        if (i18 == 18 || i18 == 50 || i18 == 49) {
            String name = getName();
            if (!x8.K0(name)) {
                m2.j("MicroMsg.emoji.EmojiInfo", "#getBitmap, name = " + name, null);
                String strReplaceAll = name.startsWith("jsb") ? "jsb" : name.startsWith("dice") ? "dice" : name.replaceAll(".png", "");
                try {
                    int identifier = context.getResources().getIdentifier(strReplaceAll, "drawable", context.getPackageName());
                    m2.j("MicroMsg.emoji.EmojiInfo", "#getBitmap, get res identifier, name = " + strReplaceAll + ", resId = " + identifier, null);
                    Bitmap bitmapG0 = x.G0(context.getResources().getDrawable(identifier));
                    m2.j("MicroMsg.emoji.EmojiInfo", "id:%s width:%s height:%s", Integer.valueOf(this.field_catalog), Integer.valueOf(bitmapG0.getWidth()), Integer.valueOf(bitmapG0.getHeight()));
                    return bitmapG0;
                } catch (Resources.NotFoundException e16) {
                    m2.n("MicroMsg.emoji.EmojiInfo", e16, "get res fail, name = " + strReplaceAll, new Object[0]);
                    return null;
                }
            }
            m2.j("MicroMsg.emoji.EmojiInfo", "name is null", null);
        } else {
            if (i18 == 17) {
                String name2 = getName();
                if (x8.K0(name2)) {
                    m2.j("MicroMsg.emoji.EmojiInfo", "name is null", null);
                } else {
                    name2 = (x8.K0(j()) ? getName() : j()).replaceAll(".png", "");
                }
                m2.j("MicroMsg.emoji.EmojiInfo", "[addEmoji] drawable name:%s", name2);
                Bitmap bitmapG02 = x.G0(context.getResources().getDrawable(context.getResources().getIdentifier(name2, "drawable", a3.f181961b)));
                m2.j("MicroMsg.emoji.EmojiInfo", "id:%s width:%s height:%s", Integer.valueOf(this.field_catalog), Integer.valueOf(bitmapG02.getWidth()), Integer.valueOf(bitmapG02.getHeight()));
                return bitmapG02;
            }
            String strI0 = i0();
            boolean zK = w6.k(strI0);
            m2.j("MicroMsg.emoji.EmojiInfo", "[addEmoji] thumbPath:%s isExist:%s", strI0, Boolean.valueOf(zK));
            if (zK) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                com.tencent.mm.graphics.e.d(strI0, options);
                int i19 = options.outHeight;
                Bitmap bitmapQ = (i19 >= i16 || (i17 = options.outWidth) >= i16) ? x.q(strI0, i16, i16, true, false) : x.q(strI0, i19, i17, true, false);
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(this.field_catalog);
                objArr[1] = Integer.valueOf(bitmapQ == null ? 0 : bitmapQ.getWidth());
                if (bitmapQ != null) {
                    height = bitmapQ.getHeight();
                }
                objArr[2] = Integer.valueOf(height);
                m2.j("MicroMsg.emoji.EmojiInfo", "id:%s width:%s height:%s", objArr);
                return bitmapQ;
            }
            String strX0 = X0();
            boolean zK2 = w6.k(strX0);
            if (zK2) {
                byte[] bArrZ = ((g) ((qt1.s) n0.c(qt1.s.class))).fa().z(this);
                if (bArrZ == null) {
                    m2.e("MicroMsg.emoji.EmojiInfo", "bytes is null!", null);
                    return null;
                }
                m2.j("MicroMsg.emoji.EmojiInfo", "bytes size:%s", Integer.valueOf(bArrZ.length));
                Bitmap bitmapA = y1.h(bArrZ) ? v.a(bArrZ) : x.E(bArrZ, i16, i16, null);
                if (bitmapA != null) {
                    m2.j("MicroMsg.emoji.EmojiInfo", "emoji:%s width:%s height:%s", this, Integer.valueOf(bitmapA.getWidth()), Integer.valueOf(bitmapA.getHeight()));
                }
                return bitmapA;
            }
            m2.s("MicroMsg.emoji.EmojiInfo", "[addEmoji] Path:%s isExist:%s", strX0, Boolean.valueOf(zK2));
        }
        m2.j("MicroMsg.emoji.EmojiInfo", "emoji:%s", this);
        return null;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String getAesKey() {
        return this.field_aeskey;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String getAuthKey() {
        return this.field_tpauthkey;
    }

    @Override // gl.r2, ht4.f0
    public e0 getDBInfo() {
        return f183366z2;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int getGroup() {
        return this.field_catalog;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String getGroupId() {
        return this.field_groupId;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int getHeight() {
        return this.field_height;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int getIndex() {
        return this.field_idx;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String getMd5() {
        String str = this.field_md5;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String getName() {
        String str = this.field_name;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int getSize() {
        return this.field_size;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int getType() {
        return this.field_type;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int getWidth() {
        return this.field_width;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int h0() {
        if (x8.K0(this.field_attr)) {
            return 0;
        }
        try {
            byte[] bArrDecode = Base64.decode(this.field_attr, 0);
            ze0 ze0Var = new ze0();
            ze0Var.parseFrom(bArrDecode);
            return ze0Var.f415956e;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String i0() {
        String strX0 = X0();
        String strConcat = strX0 == null ? null : strX0.concat("_cover");
        if (!m.k(this)) {
            return strConcat;
        }
        return b.e() + "emoji/cover/" + getMd5() + "_cover";
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String j() {
        String str = this.field_content;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String j0() {
        return this.field_attachTextColor;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String j1() {
        return this.field_designerID;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public boolean k() {
        int i16 = this.field_catalog;
        return i16 == 50 || i16 == 49;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String k0() {
        return this.field_cdnUrl;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public long k1() {
        return this.field_captureEnterTime;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public EmotionStrategyInfo m0() {
        return this.f183374y2;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String n1() {
        return this.field_externMd5;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int o0() {
        return this.field_captureStatus;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public b7 o1() {
        int i16 = this.field_captureStatus;
        b7 b7Var = b7.STATUS_SUCCESS;
        return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? b7Var : b7.STATUS_UPLOAD_FAIL : b7.STATUS_UPLOADING : b7.STATUS_MIX_FAIL : b7.STATUS_MIXING : b7Var;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String p0() {
        return this.field_attachedText;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int q1() {
        return this.field_reserved3;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public String r0() {
        return this.field_attr;
    }

    public void reset() {
        this.field_md5 = "";
        this.field_svrid = "";
        this.field_catalog = 65;
        this.field_type = 1;
        this.field_size = 0;
        this.field_start = 0;
        this.field_state = 0;
        this.field_name = "";
        this.field_content = "";
        this.field_reserved1 = "";
        this.field_reserved2 = "";
        this.field_reserved3 = 0;
        this.field_reserved4 = 0;
        this.field_app_id = "";
        this.field_temp = 0;
        this.field_captureStatus = 0;
        this.field_captureUploadErrCode = 0;
        this.field_captureUploadCounter = 0;
        this.field_imitateMd5 = "";
        this.field_attachedEmojiMD5 = new byte[0];
        this.f183372w2 = "";
        this.f183374y2 = null;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int s1() {
        if (x8.K0(this.field_attr)) {
            return 0;
        }
        try {
            byte[] bArrDecode = Base64.decode(this.field_attr, 0);
            ze0 ze0Var = new ze0();
            ze0Var.parseFrom(bArrDecode);
            return ze0Var.f415957f;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public void setType(int i16) {
        this.field_type = i16;
    }

    public String toString() {
        return "field_md5:" + this.field_md5 + "\nfield_svrid:" + this.field_svrid + "\nfield_catalog:" + this.field_catalog + "\nfield_type:" + this.field_type + "\nfield_size:" + this.field_size + "\nfield_start:" + this.field_start + "\nfield_state:" + this.field_state + "\nfield_name:" + this.field_name + "\nfield_content:" + this.field_content + "\nfield_reserved1:" + this.field_reserved1 + "\nfield_reserved2:" + this.field_reserved2 + "\nfield_reserved3:" + this.field_reserved3 + "\nfield_reserved4:" + this.field_reserved4 + "\nfield_app_id:" + this.field_app_id + "\nfield_groupId:" + this.field_groupId + "\nfield_lastUseTime:" + this.field_lastUseTime + "\nfield_framesInfo:" + this.field_framesInfo + "\nfield_idx:" + this.field_idx + "\nfield_temp:" + this.field_temp + "\nfield_source:" + this.field_source + "\nfield_needupload:" + this.field_needupload + "\nfield_designerID:" + this.field_designerID + "\nfield_thumbUrl:" + this.field_thumbUrl + "\nfield_captureStatus:" + this.field_captureStatus + "\nfield_captureUploadErrCode" + this.field_captureUploadErrCode + "\nfield_captureUploadCounter" + this.field_captureUploadCounter + "\n";
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public void u0(b7 b7Var) {
        this.field_captureStatus = b7Var.ordinal();
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public void w1(int i16) {
        this.field_state = i16;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f183367r2);
        parcel.writeString(this.field_md5);
        parcel.writeString(this.field_svrid);
        parcel.writeInt(this.field_catalog);
        parcel.writeInt(this.field_type);
        parcel.writeInt(this.field_size);
        parcel.writeInt(this.field_start);
        parcel.writeInt(this.field_state);
        parcel.writeString(this.field_name);
        parcel.writeString(this.field_content);
        parcel.writeString(this.field_reserved1);
        parcel.writeString(this.field_reserved2);
        parcel.writeInt(this.field_reserved3);
        parcel.writeInt(this.field_reserved4);
        parcel.writeString(this.field_app_id);
        parcel.writeString(this.field_groupId);
        parcel.writeLong(this.field_lastUseTime);
        parcel.writeString(this.field_framesInfo);
        parcel.writeInt(this.field_idx);
        parcel.writeInt(this.field_temp);
        parcel.writeInt(this.field_source);
        parcel.writeInt(this.field_needupload);
        parcel.writeString(this.field_designerID);
        parcel.writeString(this.field_thumbUrl);
        parcel.writeString(this.field_cdnUrl);
        parcel.writeString(this.field_encrypturl);
        parcel.writeString(this.field_aeskey);
        parcel.writeInt(this.field_width);
        parcel.writeInt(this.field_height);
        parcel.writeString(this.field_activityid);
        parcel.writeLong(this.systemRowid);
        parcel.writeString(this.field_wxamMd5);
        parcel.writeString(this.field_attachedText);
        parcel.writeInt(this.field_captureStatus);
        byte[] bArr = this.field_attachedEmojiMD5;
        if (bArr == null || bArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(this.field_attachedEmojiMD5);
        }
        parcel.writeString(this.field_imitateMd5);
        parcel.writeInt(this.field_captureUploadErrCode);
        parcel.writeInt(this.field_captureUploadCounter);
        parcel.writeLong(this.field_captureEnterTime);
        parcel.writeString(this.field_lensId);
        parcel.writeString(this.field_attachTextColor);
        parcel.writeInt(this.field_captureScene);
        parcel.writeString(this.field_externMd5);
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public int x1() {
        return this.f183371v2;
    }

    public synchronized Bitmap y0(Context context, boolean z16) {
        Bitmap bitmapF;
        if (w6.k(i0()) && (bitmapF = x.F(i0(), null)) != null) {
            return bitmapF;
        }
        Bitmap bitmapDecodeThumb = MMGIFJNIFactory.INSTANCE.decodeThumb(this);
        if (bitmapDecodeThumb != null) {
            try {
                x.z0(bitmapDecodeThumb, 100, Bitmap.CompressFormat.PNG, i0(), false);
            } catch (IOException e16) {
                m2.n("MicroMsg.emoji.EmojiInfo", e16, "save emoji thumb error", new Object[0]);
            }
        }
        return bitmapDecodeThumb;
    }

    @Override // com.tencent.mm.api.IEmojiInfo
    public c7 z1() {
        int i16 = this.field_captureUploadErrCode;
        c7 c7Var = c7.ERR_OTHERS;
        switch (i16) {
            case 0:
                return c7.ERR_SUCCESS;
            case 1:
                return c7.ERR_NON_NETWORK;
            case 2:
                return c7.ERR_WIFI_NETWORK;
            case 3:
                return c7.ERR_MOBILE_NETWORK;
            case 4:
                return c7.ERR_NOT_COMPLETED;
            case 5:
                return c7.ERR_OVER_LIMIT;
            case 6:
            default:
                return c7Var;
            case 7:
                return c7.ERR_LOCAL_FILE;
            case 8:
                return c7.ERR_OVER_SIZE;
            case 9:
                return c7.ERR_SPAM;
            case 10:
                return c7.ERR_OVER_UPLOAD_TIME;
        }
    }

    public EmojiInfo(String str) {
        this.f183371v2 = 2;
        this.f183367r2 = str;
        reset();
    }

    public EmojiInfo(IEmojiInfo iEmojiInfo) {
        this.f183371v2 = 2;
        this.f183367r2 = s.f299225a.c();
        this.field_md5 = iEmojiInfo.getMd5();
        this.field_groupId = iEmojiInfo.getGroupId();
        this.field_name = iEmojiInfo.getName();
        this.field_app_id = iEmojiInfo.Y();
        this.field_content = iEmojiInfo.j();
        this.field_type = iEmojiInfo.getType();
        this.field_size = iEmojiInfo.getSize();
        this.field_width = iEmojiInfo.getWidth();
        this.field_height = iEmojiInfo.getHeight();
        this.field_catalog = iEmojiInfo.getGroup();
        this.field_cdnUrl = iEmojiInfo.k0();
        this.field_aeskey = iEmojiInfo.getAesKey();
        this.field_externMd5 = iEmojiInfo.n1();
        this.field_externUrl = iEmojiInfo.d0();
        this.field_encrypturl = iEmojiInfo.O1();
        this.field_designerID = iEmojiInfo.j1();
        this.field_thumbUrl = iEmojiInfo.M();
        this.field_activityid = iEmojiInfo.Q();
        this.field_attachedText = iEmojiInfo.p0();
        this.field_attachTextColor = iEmojiInfo.j0();
        this.field_lensId = iEmojiInfo.I1();
        this.field_tpurl = iEmojiInfo.A0();
        this.field_tpauthkey = iEmojiInfo.getAuthKey();
    }

    public EmojiInfo(Parcel parcel) {
        this.f183371v2 = 2;
        this.f183367r2 = parcel.readString();
        this.field_md5 = parcel.readString();
        this.field_svrid = parcel.readString();
        this.field_catalog = parcel.readInt();
        this.field_type = parcel.readInt();
        this.field_size = parcel.readInt();
        this.field_start = parcel.readInt();
        this.field_state = parcel.readInt();
        this.field_name = parcel.readString();
        this.field_content = parcel.readString();
        this.field_reserved1 = parcel.readString();
        this.field_reserved2 = parcel.readString();
        this.field_reserved3 = parcel.readInt();
        this.field_reserved4 = parcel.readInt();
        this.field_app_id = parcel.readString();
        this.field_groupId = parcel.readString();
        this.field_lastUseTime = parcel.readLong();
        this.field_framesInfo = parcel.readString();
        this.field_idx = parcel.readInt();
        this.field_temp = parcel.readInt();
        this.field_source = parcel.readInt();
        this.field_needupload = parcel.readInt();
        this.field_designerID = parcel.readString();
        this.field_thumbUrl = parcel.readString();
        this.field_cdnUrl = parcel.readString();
        this.field_encrypturl = parcel.readString();
        this.field_aeskey = parcel.readString();
        this.field_width = parcel.readInt();
        this.field_height = parcel.readInt();
        this.field_activityid = parcel.readString();
        this.systemRowid = parcel.readLong();
        this.field_wxamMd5 = parcel.readString();
        this.field_attachedText = parcel.readString();
        this.field_captureStatus = parcel.readInt();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            this.field_attachedEmojiMD5 = bArr;
            parcel.readByteArray(bArr);
        }
        this.field_imitateMd5 = parcel.readString();
        this.field_captureUploadErrCode = parcel.readInt();
        this.field_captureUploadCounter = parcel.readInt();
        this.field_captureEnterTime = parcel.readLong();
        this.field_lensId = parcel.readString();
        this.field_attachTextColor = parcel.readString();
        this.field_captureScene = parcel.readInt();
        this.field_externMd5 = parcel.readString();
    }
}
