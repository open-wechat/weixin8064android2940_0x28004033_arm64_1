package fl3;

import android.util.Base64;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPullDownWidgetDemoUI;

/* loaded from: classes9.dex */
public final class c5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPullDownWidgetDemoUI f231335d;

    public c5(RepairerPullDownWidgetDemoUI repairerPullDownWidgetDemoUI) {
        this.f231335d = repairerPullDownWidgetDemoUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e64.t tVar = new e64.t();
        tVar.f219338d = 0;
        tVar.f219339e = 1;
        RepairerPullDownWidgetDemoUI repairerPullDownWidgetDemoUI = this.f231335d;
        View view = repairerPullDownWidgetDemoUI.f;
        if (view == null) {
            kotlin.jvm.internal.o.o("btnSetDemo");
            throw null;
        }
        if (repairerPullDownWidgetDemoUI.e == null) {
            kotlin.jvm.internal.o.o("layoutContainer");
            throw null;
        }
        new e64.j0();
        view.setOnClickListener(new z4(repairerPullDownWidgetDemoUI));
        View view2 = repairerPullDownWidgetDemoUI.g;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("btnSetMusic");
            throw null;
        }
        if (repairerPullDownWidgetDemoUI.e == null) {
            kotlin.jvm.internal.o.o("layoutContainer");
            throw null;
        }
        repairerPullDownWidgetDemoUI.getClass();
        e64.j0 j0Var = new e64.j0();
        j0Var.f219189d = "1";
        j0Var.f219191f = "<MusicVideoStatusOpenParams>\n<FinderMVSongInfo>\n    <songName>\u6c38\u4e0d\u5931\u8054\u7684\u7231\uff08\u300a\u5c0f\u5996\u7684\u91d1\u8272\u57ce\u5821\u300b\u620f\u5267\u4e3b\u9898\u66f2\uff09</songName>\n    <singer>\u5468\u5174\u54f2</singer>\n    <musicDataUrl>http://c6.y.qq.com/rsc/fcgi-bin/fcg_pyq_play.fcg?songid=&amp;songmid=004c4CEB3jfz7a&amp;songtype=1&amp;fromtag=46&amp;uin=414367047&amp;code=85A88</musicDataUrl>\n    <musicAppId>wx5aa333606550dfd5</musicAppId>\n    <musicWebUrl>https://i.y.qq.com/v8/playsong.html?platform=11&amp;appshare=android_qq&amp;appversion=10090506&amp;hosteuin=7e6PoiCloevl&amp;songmid=004c4CEB3jfz7a&amp;type=0&amp;appsongtype=1&amp;_wv=1&amp;source=weixin&amp;ADTAG=wxfshare</musicWebUrl>\n    <songId>qqmusic_202550561</songId>\n    <lyric>[ti:\u6c38\u4e0d\u5931\u8054\u7684\u7231&#x20;(\u539f\u521b\u6982\u5ff5\u7248)&#x20;(\u300a\u5c0f\u5996\u7684\u91d1\u8272\u57ce\u5821\u300b\u620f\u5267\u4e3b\u9898\u66f2)]&#x0A;[ar:\u5468\u5174\u54f2]&#x0A;[al:\u6c38\u4e0d\u5931\u8054\u7684\u7231]&#x0A;[by:]&#x0A;[offset:0]&#x0A;[00:00.00]\u6c38\u4e0d\u5931\u8054\u7684\u7231&#x20;(Unbreakable&#x20;Love)&#x20;-&#x20;\u5468\u5174\u54f2&#x20;(Eric&#x20;Chou)&#x0A;[00:04.61]\u8bcd\uff1a\u9976\u96ea\u6f2b&#x0A;[00:09.22]\u66f2\uff1a\u5468\u5174\u54f2&#x0A;[00:13.83]\u7f16\u66f2\uff1a\u5415\u5723\u6590&#x0A;[00:18.44]\u5236\u4f5c\u4eba\uff1a\u8881\u4f1f\u7fd4/\u5415\u5723\u6590&#x0A;[00:23.05]\u4eb2\u7231\u7684\u4f60\u8eb2\u5728\u54ea\u91cc\u53d1\u5446&#x0A;[00:27.31]&#x0A;[00:28.79]\u6709\u4ec0\u4e48\u5fc3\u4e8b\u8fd8\u65e0\u6cd5\u91ca\u6000&#x0A;[00:32.75]&#x0A;[00:34.37]\u6211\u4eec\u603b\u628a\u4eba\u751f\u60f3\u5f97\u592a\u574f&#x0A;[00:38.23]&#x0A;[00:39.99]\u50cf\u65c1\u4eba\u4e0d\u5141\u8bb8\u6211\u4eec\u7684\u602a&#x0A;[00:44.09]&#x0A;[00:45.69]\u6bcf\u4e00\u7247\u4e0e\u4f17\u4e0d\u540c\u7684\u4e91\u5f69&#x0A;[00:49.79]&#x0A;[00:51.38]\u90fd\u9700\u8981\u627e\u5230\u5929\u7a7a\u53bb\u5b58\u5728&#x0A;[00:55.15]&#x0A;[00:56.96]\u6211\u4eec\u90fd\u4e60\u60ef\u4e86\u539f\u5730\u5f98\u5f8a&#x0A;[01:01.18]&#x0A;[01:02.61]\u5374\u65e0\u6cd5\u4e60\u60ef\u88ab\u4f9d\u8d56&#x0A;[01:07.05]&#x0A;[01:08.97]\u4f60\u7ed9\u6211&#x20;\u8fd9\u4e00\u8f88\u5b50\u90fd\u4e0d\u60f3\u5931\u8054\u7684\u7231&#x0A;[01:15.07]&#x0A;[01:15.60]\u76f8\u4fe1\u7231\u7684\u5f81\u9014\u5c31\u662f\u661f\u8fb0\u5927\u6d77&#x0A;[01:20.62]\u7f8e\u597d\u5267\u60c5&#x20;\u4e0d\u4f1a\u66f4\u6539&#x0A;[01:25.82]\u662f\u547d\u8fd0\u6700\u597d\u7684\u5b89\u6392&#x0A;[01:30.95]&#x0A;[01:31.50]\u4f60\u662f\u6211&#x0A;[01:33.30]\u8fd9\u4e00\u8f88\u5b50\u90fd\u4e0d\u60f3\u5931\u8054\u7684\u7231&#x0A;[01:37.55]&#x0A;[01:38.27]\u4f55\u82e6\u6b8b\u5fcd\u903c\u6211\u628a\u624b\u8f7b\u8f7b\u653e\u5f00&#x0A;[01:43.18]\u8bf7\u5feb\u56de\u6765&#x20;\u60f3\u542c\u4f60\u8bf4&#x0A;[01:48.43]\u8bf4\u4f60\u8fd8\u5728&#x0A;[01:51.75]&#x0A;[02:16.17]\u8d70\u8fc7\u966a\u4f60\u770b\u6d41\u661f\u7684\u5929\u53f0&#x0A;[02:20.17]&#x0A;[02:21.71]\u71ac\u8fc7\u5931\u53bb\u4f60\u6f2b\u957f\u7684\u7b49\u5f85&#x0A;[02:25.87]&#x0A;[02:27.36]\u597d\u62c5\u5fc3\u6ca1\u4eba\u61c2\u4f60\u7684\u65e0\u5948&#x0A;[02:31.57]&#x0A;[02:32.97]\u79bb\u5f00\u6211\u8c01\u8fd8\u628a\u4f60\u5f53\u5c0f\u5b69&#x0A;[02:36.97]&#x0A;[02:38.79]\u6211\u731c\u4f60\u4e00\u5b9a\u4e5f\u4f1a\u60f3\u5ff5\u6211&#x0A;[02:42.81]&#x0A;[02:44.23]\u4e5f\u6015\u6211\u5931\u843d\u5728\u832b\u832b\u4eba\u6d77&#x0A;[02:48.15]&#x0A;[02:49.90]\u6ca1\u5173\u7cfb\u53ea\u8981\u4f60\u80af\u56de\u5934\u671b&#x0A;[02:54.05]&#x0A;[02:55.52]\u4f1a\u53d1\u73b0\u6211\u4e00\u76f4\u90fd\u5728&#x0A;[03:00.34]&#x0A;[03:01.93]\u4f60\u7ed9\u6211&#x20;\u8fd9\u4e00\u8f88\u5b50\u90fd\u4e0d\u60f3\u5931\u8054\u7684\u7231&#x0A;[03:07.86]&#x0A;[03:08.77]\u4f60\u7684\u6bcf\u6761\u8baf\u606f\u90fd\u662f\u5fc3\u8df3\u8282\u62cd&#x0A;[03:13.55]\u6bcf\u79d2\u90fd\u60f3&#x20;\u62e5\u4f60\u5165\u6000&#x0A;[03:18.78]\u5168\u4e16\u754c\u4f60\u6700\u53ef\u7231&#x0A;[03:23.87]&#x0A;[03:24.59]\u4f60\u662f\u6211&#x20;\u8fd9\u4e00\u8f88\u5b50\u90fd\u4e0d\u60f3\u5931\u8054\u7684\u7231&#x0A;[03:30.46]&#x0A;[03:31.08]\u5c31\u7b97\u4f60\u7684\u547c\u5438\u8fdc\u5728\u5343\u5c71\u4e4b\u5916&#x0A;[03:36.09]\u8bf7\u4f60\u76f8\u4fe1&#x20;\u6211\u7ed9\u7684\u7231&#x0A;[03:41.35]\u503c\u5f97\u4f60\u7231</lyric>\n    <albumName>\u5982\u679c\u96e8\u4e4b\u540e</albumName>\n    <albumUrl>http://y.gtimg.cn/music/photo_new/T002R500x500M000003xoLyf0Xj3Oe_1.jpg</albumUrl>\n    <genre>Rock&#x20;\u6447\u6eda</genre>\n    <publicTime></publicTime>\n    <publicTimeS>1513267200</publicTimeS>\n    <extraInfo></extraInfo>\n    <identification></identification>\n    <duration>259668</duration>\n</FinderMVSongInfo>\n<musicShareItem><mvObjectId>13537773606918162528</mvObjectId><mvNonceId>15477112920566613854</mvNonceId><mvCoverUrl>http://wxapp.tc.qq.com/251/20350/stodownload?encfilekey=XGocBFxVWK5dcyOOqpEU47RpBHQIvlhnZAn5bY8k59AkoMZb59VXcoicCFuH0s5rRCp5Z1h5hKiankTWKpgUx9ZibFQzPzclxLw4TX0HWicNo05LGEDUA4zrPSKKbUrH7Ldx8AuVNRpLeAo0RqQ97zykBSLemflAfuicgVZbiabVMjqlxlg4p3W4kLSQ&amp;adaptivelytrans=0&amp;bizid=1023&amp;dotrans=0&amp;hy=SH&amp;idx=1&amp;m=7764a411e365bbfe048f079b2d6ec8fe&amp;token=x5Y29zUxcibDL4kjgECWmgYIjC6afK7YsLITpOickQAibbibrd2icfwEBtuIlrLkGpqoN</mvCoverUrl><mvMakerFinderNickname>\u5927\u578b\u7cbe\u5206\u73b0\u573a-</mvMakerFinderNickname><mvSingerName></mvSingerName><mvAlbumName></mvAlbumName><mvMusicGenre></mvMusicGenre><mvIssueDate>0</mvIssueDate><mvIdentification></mvIdentification><musicDuration>0</musicDuration><mvExtInfo>null</mvExtInfo></musicShareItem>\n</MusicVideoStatusOpenParams>";
        view2.setOnClickListener(new z4(repairerPullDownWidgetDemoUI));
        Object value = ((oh5.n) repairerPullDownWidgetDemoUI.h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view3 = (View) value;
        if (repairerPullDownWidgetDemoUI.e == null) {
            kotlin.jvm.internal.o.o("layoutContainer");
            throw null;
        }
        e64.j0 j0Var2 = new e64.j0();
        j0Var2.f219189d = "1";
        byte[] bytes = "{\"feedId\":\"13548507870956427363\",\"nickname\":\"\u641e\u7b11\u7684\u9a6c\u59d0\u59d0\",\"mediaType\":4,\"mediaList\":[{\"mediaType\":4,\"url\":\"http:\\/\\/wxapp.tc.qq.com\\/251\\/20302\\/stodownload?encfilekey=RBfjicXSHKCOONJnTbRmmlD8cOQPXE48ibk28aQkWiaibPAGmnFwfiaicdHzFmC8Xib3lp8wQDcurfFsIeXsIrJOxZM3cgnjEIcGTrGJGFaibCribvBkJJR44jzK9rrQzfic57CbT848ojDEhMRdzxSqFkTmUP16TdvK0l6In2kibMNTKL2GkU&adaptivelytrans=0&bizid=1023&dotrans=770&hy=SH&idx=1&m=78f2191d4f3bc58cc1c3cada01d963a5&scene=0\",\"url_token\":\"&token=x5Y29zUxcibBS38aOqRFIQ87WbwiblzFWMZdS4fA6BXnzibn4thdqic58QmQ8OLUibHhwibMV4vg3Vuck\",\"thumbUrl\":\"http:\\/\\/wxapp.tc.qq.com\\/251\\/20304\\/stodownload?encfilekey=jEXicia3muM3GjTlk1Z3kYCefzc4VU4EASuOwDeckXh5Rug76ZL97cxCCpvaFtHBsGREKibHnyTyzttmgvYvrgVzfuXsoUl1hqyK7Vkna0qvyzo7icfnWniaahDQTGHlxQ4ACJsIFics7seddFBsjibc0N2iaiaibY1T3AA2AqR5dWUvforxA&adaptivelytrans=0&bizid=1023&dotrans=0&hy=SH&idx=1&m=38713687ec5f097bd8969a30b083fc46\",\"thumb_url_token\":\"&token=cztXnd9GyrHT1jF33iahtW5WKoMicnJlTUZCMdAJYQKoJ5W9KsBSCfBWd5dic7zQcCL\",\"decodeKey\":\"840422575\",\"width\":576,\"height\":1024,\"videoDuration\":20,\"mediaId\":\"finder_video_xV0_8d2f73ca02ea8d0128babfa43c63d7bc\",\"mediaPath\":\"\\/storage\\/emulated\\/0\\/Android\\/data\\/com.tencent.mm\\/MicroMsg\\/7ea3dbb6194e65c68e99b7065d4a74e8\\/finder\\/video\\/finder_video_xV0_8d2f73ca02ea8d0128babfa43c63d7bc\",\"fileFormat\":\"xV0\",\"thumbUrlToken\":\"&token=cztXnd9GyrHT1jF33iahtW5WKoMicnJlTUZCMdAJYQKoJ5W9KsBSCfBWd5dic7zQcCL\",\"thumbPath\":\"\\/storage\\/emulated\\/0\\/Android\\/data\\/com.tencent.mm\\/MicroMsg\\/7ea3dbb6194e65c68e99b7065d4a74e8\\/finder\\/image\\/finder_image_thumb_image_8d2f73ca02ea8d0128babfa43c63d7bc\"}]}".getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        j0Var2.f219191f = Base64.encodeToString(bytes, 0, bytes.length, 0);
        view3.setOnClickListener(new z4(repairerPullDownWidgetDemoUI));
    }
}
