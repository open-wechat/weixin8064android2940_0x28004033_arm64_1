package com.tencent.tmassistantsdk.openSDK.param;

import android.text.TextUtils;
import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.param.jce.IPCCmd;
import com.tencent.tmassistantsdk.openSDK.param.jce.IPCHead;
import com.tencent.tmassistantsdk.openSDK.param.jce.IPCRequest;
import com.tencent.tmassistantsdk.openSDK.param.jce.IPCResponse;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.tmassistantsdk.util.GlobalUtil;

/* loaded from: classes11.dex */
public class IPCPackageTools {
    protected static final String CHILD_NAME = ".jce.";
    static final String CRYPT_KEY = "ji*9^&43U0X-~./(";
    private static final String TAG = "IPCPackageTools";
    protected static int mReqId;

    public static IPCRequest buildIpcRequest(JceStruct jceStruct) {
        if (jceStruct == null) {
            return null;
        }
        IPCRequest iPCRequest = new IPCRequest();
        IPCHead iPCHead = new IPCHead();
        int i16 = mReqId;
        mReqId = i16 + 1;
        iPCHead.requestId = i16;
        iPCHead.cmdId = getCmdId(jceStruct);
        iPCHead.hostPackageName = GlobalUtil.getAppPackageName(GlobalUtil.getInstance().getContext());
        iPCHead.hostVersionCode = String.valueOf(GlobalUtil.getAppVersionCode(GlobalUtil.getInstance().getContext()));
        iPCRequest.head = iPCHead;
        iPCRequest.body = jceStruct2ByteArray(jceStruct);
        return iPCRequest;
    }

    public static byte[] buildPostData(IPCRequest iPCRequest) {
        if (iPCRequest == null) {
            return null;
        }
        iPCRequest.body = ProtocolPackage.encrypt(iPCRequest.body, CRYPT_KEY.getBytes());
        return jceStruct2ByteArray(iPCRequest);
    }

    private static JceStruct createFromRequest(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (JceStruct) Class.forName((IPCPackageTools.class.getPackage().getName() + CHILD_NAME + str) + "Response").newInstance();
        } catch (ClassNotFoundException e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return null;
        } catch (IllegalAccessException e17) {
            m2.n(TAG, e17, "", new Object[0]);
            return null;
        } catch (InstantiationException e18) {
            m2.n(TAG, e18, "", new Object[0]);
            return null;
        }
    }

    public static int getCmdId(JceStruct jceStruct) {
        if (jceStruct == null) {
            return -1;
        }
        return IPCCmd.convert(jceStruct.getClass().getSimpleName().substring(0, r2.length() - 7)).value();
    }

    public static byte[] jceStruct2ByteArray(JceStruct jceStruct) {
        return ProtocolPackage.jceStructToUTF8Byte(jceStruct);
    }

    public static JceStruct unpackBodyStruct(IPCResponse iPCResponse) {
        JceStruct jceStructCreateFromRequest = createFromRequest(IPCCmd.convert(iPCResponse.head.cmdId).toString());
        if (jceStructCreateFromRequest != null) {
            byte[] bArr = iPCResponse.body;
            if (bArr.length > 0) {
                try {
                    JceInputStream jceInputStream = new JceInputStream(bArr);
                    jceInputStream.setServerEncoding(ProtocolPackage.ServerEncoding);
                    jceStructCreateFromRequest.readFrom(jceInputStream);
                    return jceStructCreateFromRequest;
                } catch (Exception e16) {
                    m2.n(TAG, e16, "", new Object[0]);
                }
            }
        }
        return null;
    }

    public static IPCResponse unpackPackage(byte[] bArr) {
        if (bArr != null && bArr.length >= 4) {
            IPCResponse iPCResponse = new IPCResponse();
            try {
                JceInputStream jceInputStream = new JceInputStream(bArr);
                jceInputStream.setServerEncoding(ProtocolPackage.ServerEncoding);
                iPCResponse.readFrom(jceInputStream);
                if (!TextUtils.isEmpty(iPCResponse.head.hostPackageName)) {
                    iPCResponse.body = ProtocolPackage.decrypt(iPCResponse.body, CRYPT_KEY.getBytes());
                }
                return iPCResponse;
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
        return null;
    }
}
