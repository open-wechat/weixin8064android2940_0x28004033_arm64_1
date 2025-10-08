package com.tencent.wechat.aff.emoticon;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.f7;
import java.util.ArrayList;
import wq4.af0;
import wq4.fa0;

/* loaded from: classes9.dex */
public class w extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final w f202745b = new w();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_J6WrF5CiOK f202746a;

    public w() {
        ZIDL_J6WrF5CiOK zIDL_J6WrF5CiOK = new ZIDL_J6WrF5CiOK();
        this.f202746a = zIDL_J6WrF5CiOK;
        this.zidlCreateName = "emoticon.EmoticonFinderDesignerDataSource@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_emoticon", "aff_biz");
        zIDL_J6WrF5CiOK.ZIDL_J6WrF5CiOC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public ArrayList a(int i16) {
        return ZidlUtil.mmpbListUnSerializeFromBasic(af0.B, this.f202746a.ZIDL_C(this.nativeHandler, i16));
    }

    public ArrayList b(int i16) {
        return ZidlUtil.mmpbListUnSerializeFromBasic(fa0.f398913h, this.f202746a.ZIDL_D(this.nativeHandler, i16));
    }

    public ArrayList c(int i16) {
        return ZidlUtil.mmpbListUnSerializeFromBasic(f7.T, this.f202746a.ZIDL_E(this.nativeHandler, i16));
    }
}
