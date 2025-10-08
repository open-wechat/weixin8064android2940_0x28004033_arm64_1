package qo4;

import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes7.dex */
public abstract class w {

    /* renamed from: a */
    public static HashMap f338565a;

    public static int a(String str) {
        if (((pa0.f2) ((qa0.w) bv4.n0.c(qa0.w.class))).da(str)) {
            return ((pa0.f2) ((qa0.w) bv4.n0.c(qa0.w.class))).ga();
        }
        if (f338565a == null) {
            HashMap map = new HashMap();
            f338565a = map;
            map.put("avi", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("m4v", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("vob", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("mpeg", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("mpe", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("asx", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("asf", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("f4v", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("flv", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("mkv", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("wmv", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("wm", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("3gp", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("mp4", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("rmvb", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("rm", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("ra", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("ram", Integer.valueOf(R.raw.app_attach_file_icon_video));
            f338565a.put("mp3pro", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("vqf", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("cd", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("md", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("mod", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("vorbis", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("au", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("amr", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("silk", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("wma", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("mmf", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("mid", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("midi", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("mp3", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("aac", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("ape", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("aiff", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("aif", Integer.valueOf(R.raw.app_attach_file_icon_music));
            f338565a.put("jfif", Integer.valueOf(R.drawable.bv4));
            f338565a.put("tiff", Integer.valueOf(R.drawable.bv4));
            f338565a.put("tif", Integer.valueOf(R.drawable.bv4));
            f338565a.put("jpe", Integer.valueOf(R.drawable.bv4));
            f338565a.put("dib", Integer.valueOf(R.drawable.bv4));
            f338565a.put("jpeg", Integer.valueOf(R.drawable.bv4));
            f338565a.put("jpg", Integer.valueOf(R.drawable.bv4));
            f338565a.put("png", Integer.valueOf(R.drawable.bv4));
            f338565a.put("bmp", Integer.valueOf(R.drawable.bv4));
            f338565a.put("gif", Integer.valueOf(R.drawable.bv4));
            f338565a.put("rar", Integer.valueOf(R.raw.app_attach_file_icon_rar));
            f338565a.put("zip", Integer.valueOf(R.raw.app_attach_file_icon_rar));
            f338565a.put("7z", Integer.valueOf(R.raw.app_attach_file_icon_rar));
            f338565a.put("iso", Integer.valueOf(R.raw.app_attach_file_icon_rar));
            f338565a.put("cab", Integer.valueOf(R.raw.app_attach_file_icon_rar));
            f338565a.put("doc", Integer.valueOf(R.raw.app_attach_file_icon_word));
            f338565a.put("docx", Integer.valueOf(R.raw.app_attach_file_icon_word));
            f338565a.put("ppt", Integer.valueOf(R.raw.app_attach_file_icon_ppt));
            f338565a.put("pptx", Integer.valueOf(R.raw.app_attach_file_icon_ppt));
            f338565a.put("xls", Integer.valueOf(R.raw.app_attach_file_icon_excel));
            f338565a.put("xlsx", Integer.valueOf(R.raw.app_attach_file_icon_excel));
            f338565a.put("txt", Integer.valueOf(R.raw.app_attach_file_icon_txt));
            f338565a.put("rtf", Integer.valueOf(R.raw.app_attach_file_icon_txt));
            f338565a.put("pdf", Integer.valueOf(R.raw.app_attach_file_icon_pdf));
            f338565a.put("ofd", Integer.valueOf(R.raw.app_attach_file_icon_ofd));
        }
        Integer num = (Integer) f338565a.get(str);
        return num == null ? R.raw.app_attach_file_icon_unknow : num.intValue();
    }

    public static int b(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        return a((iLastIndexOf < 0 || iLastIndexOf >= str.length() + (-1)) ? "" : str.substring(iLastIndexOf + 1));
    }
}
